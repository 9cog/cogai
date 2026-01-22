"""LLM Gateway service for multi-provider chat completions."""

import asyncio
import json
import logging
import time
import uuid
from typing import Any, AsyncIterator, Optional

import httpx

from cogai.core.config import Config
from cogai.models import (
    ChatMessage,
    ChatRequest,
    ChatResponse,
    ModelConfig,
    ProviderType,
)

logger = logging.getLogger(__name__)


class LLMGateway:
    """Gateway service for multiple LLM providers.
    
    This service provides a unified interface to various LLM providers
    as extracted from the CrossTalk APK, including:
    - OpenAI (GPT-4, GPT-4o, GPT-3.5)
    - Anthropic (Claude 3.5, Claude 3)
    - Groq (Llama 3, Mixtral)
    - Google (Gemini)
    - Mistral
    - Ollama (local models)
    - Custom providers
    """
    
    def __init__(self, config: Config):
        """Initialize the LLM gateway."""
        self.config = config
        self._clients: dict[ProviderType, httpx.AsyncClient] = {}
        self._model_cache: dict[str, ModelConfig] = {}
        self._default_provider = config.services.get(
            "llm", {}
        ).default_provider or ProviderType.OPENAI
    
    async def initialize(self) -> None:
        """Initialize HTTP clients for each provider."""
        for provider_type, provider_config in self.config.llm_providers.items():
            if provider_config.enabled:
                self._clients[provider_type] = httpx.AsyncClient(
                    timeout=httpx.Timeout(120.0),
                )
                
                # Cache models
                for model in provider_config.models:
                    self._model_cache[model.model_id] = model
        
        logger.info(f"LLM Gateway initialized with {len(self._clients)} providers")
    
    async def shutdown(self) -> None:
        """Close all HTTP clients."""
        for client in self._clients.values():
            await client.aclose()
        self._clients.clear()
        logger.info("LLM Gateway shut down")
    
    async def chat(self, request: ChatRequest) -> ChatResponse:
        """Complete a chat request.
        
        Args:
            request: Chat request with messages and parameters
            
        Returns:
            ChatResponse with the assistant's message
        """
        # Determine provider
        provider = request.provider or self._default_provider
        
        # Get model config
        model_id = request.model
        if model_id == "default":
            model_id = self._get_default_model(provider)
        
        # Route to appropriate provider
        if provider == ProviderType.OPENAI:
            return await self._chat_openai(request, model_id)
        elif provider == ProviderType.ANTHROPIC:
            return await self._chat_anthropic(request, model_id)
        elif provider == ProviderType.GROQ:
            return await self._chat_groq(request, model_id)
        elif provider == ProviderType.OLLAMA:
            return await self._chat_ollama(request, model_id)
        else:
            raise ValueError(f"Unsupported provider: {provider}")
    
    async def chat_stream(
        self, request: ChatRequest
    ) -> AsyncIterator[dict[str, Any]]:
        """Stream a chat response.
        
        Args:
            request: Chat request with messages and parameters
            
        Yields:
            Chunks of the response
        """
        provider = request.provider or self._default_provider
        model_id = request.model if request.model != "default" else self._get_default_model(provider)
        
        if provider == ProviderType.OPENAI:
            async for chunk in self._stream_openai(request, model_id):
                yield chunk
        elif provider == ProviderType.ANTHROPIC:
            async for chunk in self._stream_anthropic(request, model_id):
                yield chunk
        else:
            # Fallback to non-streaming
            response = await self.chat(request)
            yield {
                "id": response.id,
                "model": response.model,
                "delta": {"content": response.message.content},
                "finish_reason": response.finish_reason,
            }
    
    def list_models(
        self, provider: Optional[ProviderType] = None
    ) -> list[dict[str, Any]]:
        """List available models.
        
        Args:
            provider: Optional provider filter
            
        Returns:
            List of model information dictionaries
        """
        models = []
        
        for provider_type, provider_config in self.config.llm_providers.items():
            if provider and provider_type != provider:
                continue
            
            if not provider_config.enabled:
                continue
            
            for model in provider_config.models:
                models.append({
                    "id": model.model_id,
                    "provider": provider_type.value,
                    "context_length": model.context_length,
                    "max_output_tokens": model.max_output_tokens,
                    "price_input": model.price_per_million_input,
                    "price_output": model.price_per_million_output,
                })
        
        return models
    
    def _get_default_model(self, provider: ProviderType) -> str:
        """Get the default model for a provider."""
        provider_config = self.config.llm_providers.get(provider)
        if provider_config and provider_config.models:
            return provider_config.models[0].model_id
        
        # Fallback defaults
        defaults = {
            ProviderType.OPENAI: "gpt-4o-mini",
            ProviderType.ANTHROPIC: "claude-3-5-sonnet-20240620",
            ProviderType.GROQ: "llama3-70b-8192",
            ProviderType.OLLAMA: "llama3.1",
        }
        return defaults.get(provider, "default")
    
    async def _chat_openai(
        self, request: ChatRequest, model_id: str
    ) -> ChatResponse:
        """Chat using OpenAI API."""
        provider_config = self.config.llm_providers.get(ProviderType.OPENAI)
        if not provider_config:
            raise RuntimeError("OpenAI provider not configured")
        
        client = self._clients.get(ProviderType.OPENAI)
        if not client:
            raise RuntimeError("OpenAI client not initialized")
        
        messages = [{"role": m.role, "content": m.content} for m in request.messages]
        
        response = await client.post(
            f"{provider_config.api_base}/chat/completions",
            headers={
                "Authorization": f"Bearer {provider_config.api_key}",
                "Content-Type": "application/json",
            },
            json={
                "model": model_id,
                "messages": messages,
                "temperature": request.temperature,
                "max_tokens": request.max_tokens,
                "top_p": request.top_p,
                "stop": request.stop,
            },
        )
        response.raise_for_status()
        data = response.json()
        
        choice = data["choices"][0]
        
        return ChatResponse(
            id=data.get("id", str(uuid.uuid4())),
            model=model_id,
            provider=ProviderType.OPENAI,
            message=ChatMessage(
                role="assistant",
                content=choice["message"]["content"],
            ),
            finish_reason=choice.get("finish_reason", "stop"),
            usage=data.get("usage", {}),
            created=data.get("created", time.time()),
        )
    
    async def _chat_anthropic(
        self, request: ChatRequest, model_id: str
    ) -> ChatResponse:
        """Chat using Anthropic API."""
        provider_config = self.config.llm_providers.get(ProviderType.ANTHROPIC)
        if not provider_config:
            raise RuntimeError("Anthropic provider not configured")
        
        client = self._clients.get(ProviderType.ANTHROPIC)
        if not client:
            raise RuntimeError("Anthropic client not initialized")
        
        # Extract system message if present
        system_message = None
        messages = []
        for m in request.messages:
            if m.role == "system":
                system_message = m.content
            else:
                messages.append({"role": m.role, "content": m.content})
        
        payload = {
            "model": model_id,
            "messages": messages,
            "max_tokens": request.max_tokens,
            "temperature": request.temperature,
        }
        if system_message:
            payload["system"] = system_message
        
        response = await client.post(
            f"{provider_config.api_base}/v1/messages",
            headers={
                "x-api-key": provider_config.api_key,
                "anthropic-version": "2023-06-01",
                "Content-Type": "application/json",
            },
            json=payload,
        )
        response.raise_for_status()
        data = response.json()
        
        content = data["content"][0]["text"] if data.get("content") else ""
        
        return ChatResponse(
            id=data.get("id", str(uuid.uuid4())),
            model=model_id,
            provider=ProviderType.ANTHROPIC,
            message=ChatMessage(role="assistant", content=content),
            finish_reason=data.get("stop_reason", "end_turn"),
            usage={
                "prompt_tokens": data.get("usage", {}).get("input_tokens", 0),
                "completion_tokens": data.get("usage", {}).get("output_tokens", 0),
            },
            created=time.time(),
        )
    
    async def _chat_groq(
        self, request: ChatRequest, model_id: str
    ) -> ChatResponse:
        """Chat using Groq API (OpenAI-compatible)."""
        provider_config = self.config.llm_providers.get(ProviderType.GROQ)
        if not provider_config:
            raise RuntimeError("Groq provider not configured")
        
        client = self._clients.get(ProviderType.GROQ)
        if not client:
            raise RuntimeError("Groq client not initialized")
        
        messages = [{"role": m.role, "content": m.content} for m in request.messages]
        
        response = await client.post(
            f"{provider_config.api_base}/chat/completions",
            headers={
                "Authorization": f"Bearer {provider_config.api_key}",
                "Content-Type": "application/json",
            },
            json={
                "model": model_id,
                "messages": messages,
                "temperature": request.temperature,
                "max_tokens": request.max_tokens,
            },
        )
        response.raise_for_status()
        data = response.json()
        
        choice = data["choices"][0]
        
        return ChatResponse(
            id=data.get("id", str(uuid.uuid4())),
            model=model_id,
            provider=ProviderType.GROQ,
            message=ChatMessage(
                role="assistant",
                content=choice["message"]["content"],
            ),
            finish_reason=choice.get("finish_reason", "stop"),
            usage=data.get("usage", {}),
            created=data.get("created", time.time()),
        )
    
    async def _chat_ollama(
        self, request: ChatRequest, model_id: str
    ) -> ChatResponse:
        """Chat using Ollama API."""
        provider_config = self.config.llm_providers.get(ProviderType.OLLAMA)
        if not provider_config:
            raise RuntimeError("Ollama provider not configured")
        
        client = self._clients.get(ProviderType.OLLAMA)
        if not client:
            raise RuntimeError("Ollama client not initialized")
        
        messages = [{"role": m.role, "content": m.content} for m in request.messages]
        
        response = await client.post(
            f"{provider_config.api_base}/api/chat",
            json={
                "model": model_id,
                "messages": messages,
                "stream": False,
                "options": {
                    "temperature": request.temperature,
                    "num_predict": request.max_tokens,
                },
            },
        )
        response.raise_for_status()
        data = response.json()
        
        return ChatResponse(
            id=str(uuid.uuid4()),
            model=model_id,
            provider=ProviderType.OLLAMA,
            message=ChatMessage(
                role="assistant",
                content=data.get("message", {}).get("content", ""),
            ),
            finish_reason="stop",
            usage={
                "prompt_tokens": data.get("prompt_eval_count", 0),
                "completion_tokens": data.get("eval_count", 0),
            },
            created=time.time(),
        )
    
    async def _stream_openai(
        self, request: ChatRequest, model_id: str
    ) -> AsyncIterator[dict[str, Any]]:
        """Stream chat using OpenAI API."""
        provider_config = self.config.llm_providers.get(ProviderType.OPENAI)
        if not provider_config:
            raise RuntimeError("OpenAI provider not configured")
        
        messages = [{"role": m.role, "content": m.content} for m in request.messages]
        
        async with httpx.AsyncClient() as client:
            async with client.stream(
                "POST",
                f"{provider_config.api_base}/chat/completions",
                headers={
                    "Authorization": f"Bearer {provider_config.api_key}",
                    "Content-Type": "application/json",
                },
                json={
                    "model": model_id,
                    "messages": messages,
                    "temperature": request.temperature,
                    "max_tokens": request.max_tokens,
                    "stream": True,
                },
                timeout=120.0,
            ) as response:
                async for line in response.aiter_lines():
                    if line.startswith("data: "):
                        data_str = line[6:]
                        if data_str == "[DONE]":
                            break
                        try:
                            data = json.loads(data_str)
                            yield data
                        except json.JSONDecodeError:
                            continue
    
    async def _stream_anthropic(
        self, request: ChatRequest, model_id: str
    ) -> AsyncIterator[dict[str, Any]]:
        """Stream chat using Anthropic API."""
        provider_config = self.config.llm_providers.get(ProviderType.ANTHROPIC)
        if not provider_config:
            raise RuntimeError("Anthropic provider not configured")
        
        system_message = None
        messages = []
        for m in request.messages:
            if m.role == "system":
                system_message = m.content
            else:
                messages.append({"role": m.role, "content": m.content})
        
        payload = {
            "model": model_id,
            "messages": messages,
            "max_tokens": request.max_tokens,
            "temperature": request.temperature,
            "stream": True,
        }
        if system_message:
            payload["system"] = system_message
        
        async with httpx.AsyncClient() as client:
            async with client.stream(
                "POST",
                f"{provider_config.api_base}/v1/messages",
                headers={
                    "x-api-key": provider_config.api_key,
                    "anthropic-version": "2023-06-01",
                    "Content-Type": "application/json",
                },
                json=payload,
                timeout=120.0,
            ) as response:
                async for line in response.aiter_lines():
                    if line.startswith("data: "):
                        try:
                            data = json.loads(line[6:])
                            yield data
                        except json.JSONDecodeError:
                            continue
