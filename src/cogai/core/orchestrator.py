"""Core orchestrator for CogAI services."""

import asyncio
import logging
from typing import Any, Optional

from cogai.models import (
    AttentionResponse,
    ChatRequest,
    ChatResponse,
    PredictionRequest,
    PredictionResponse,
    ProviderType,
    ServiceType,
    SynthesisRequest,
    SynthesisResponse,
    TranscriptionRequest,
    TranscriptionResponse,
)
from cogai.core.config import Config

logger = logging.getLogger(__name__)


class Orchestrator:
    """Central orchestrator for all CogAI services."""
    
    def __init__(self, config: Config):
        """Initialize the orchestrator with configuration."""
        self.config = config
        self._services: dict[ServiceType, Any] = {}
        self._llm_providers: dict[ProviderType, Any] = {}
        self._initialized = False
    
    async def initialize(self) -> None:
        """Initialize all enabled services."""
        if self._initialized:
            return
        
        logger.info("Initializing CogAI Orchestrator...")
        
        # Initialize speech service
        if self.config.services.get(ServiceType.SPEECH, {}).enabled:
            from cogai.services.speech import SpeechService
            self._services[ServiceType.SPEECH] = SpeechService(self.config)
            logger.info("Speech service initialized")
        
        # Initialize attention service
        if self.config.services.get(ServiceType.ATTENTION, {}).enabled:
            from cogai.services.attention import AttentionService
            self._services[ServiceType.ATTENTION] = AttentionService(self.config)
            logger.info("Attention service initialized")
        
        # Initialize prediction service
        if self.config.services.get(ServiceType.PREDICTION, {}).enabled:
            from cogai.services.prediction import PredictionService
            self._services[ServiceType.PREDICTION] = PredictionService(self.config)
            logger.info("Prediction service initialized")
        
        # Initialize LLM providers
        if self.config.services.get(ServiceType.LLM, {}).enabled:
            from cogai.services.llm import LLMGateway
            self._services[ServiceType.LLM] = LLMGateway(self.config)
            logger.info("LLM Gateway initialized")
        
        self._initialized = True
        logger.info("CogAI Orchestrator initialization complete")
    
    async def shutdown(self) -> None:
        """Shutdown all services gracefully."""
        logger.info("Shutting down CogAI Orchestrator...")
        
        for service_type, service in self._services.items():
            if hasattr(service, "shutdown"):
                await service.shutdown()
            logger.info(f"{service_type.value} service shut down")
        
        self._services.clear()
        self._initialized = False
        logger.info("CogAI Orchestrator shutdown complete")
    
    # Speech Service Methods
    
    async def transcribe(self, request: TranscriptionRequest) -> TranscriptionResponse:
        """Transcribe audio to text."""
        self._ensure_service(ServiceType.SPEECH)
        return await self._services[ServiceType.SPEECH].transcribe(request)
    
    async def synthesize(self, request: SynthesisRequest) -> SynthesisResponse:
        """Synthesize text to speech."""
        self._ensure_service(ServiceType.SPEECH)
        return await self._services[ServiceType.SPEECH].synthesize(request)
    
    # Attention Service Methods
    
    async def get_attention_state(self) -> AttentionResponse:
        """Get current user attention state."""
        self._ensure_service(ServiceType.ATTENTION)
        return await self._services[ServiceType.ATTENTION].get_state()
    
    async def start_attention_monitoring(self) -> None:
        """Start continuous attention monitoring."""
        self._ensure_service(ServiceType.ATTENTION)
        await self._services[ServiceType.ATTENTION].start_monitoring()
    
    async def stop_attention_monitoring(self) -> None:
        """Stop attention monitoring."""
        self._ensure_service(ServiceType.ATTENTION)
        await self._services[ServiceType.ATTENTION].stop_monitoring()
    
    # Prediction Service Methods
    
    async def predict(self, request: PredictionRequest) -> PredictionResponse:
        """Get app/content predictions."""
        self._ensure_service(ServiceType.PREDICTION)
        return await self._services[ServiceType.PREDICTION].predict(request)
    
    # LLM Service Methods
    
    async def chat(self, request: ChatRequest) -> ChatResponse:
        """Complete a chat request."""
        self._ensure_service(ServiceType.LLM)
        return await self._services[ServiceType.LLM].chat(request)
    
    async def chat_stream(self, request: ChatRequest):
        """Stream a chat response."""
        self._ensure_service(ServiceType.LLM)
        async for chunk in self._services[ServiceType.LLM].chat_stream(request):
            yield chunk
    
    def list_models(self, provider: Optional[ProviderType] = None) -> list[dict[str, Any]]:
        """List available models."""
        self._ensure_service(ServiceType.LLM)
        return self._services[ServiceType.LLM].list_models(provider)
    
    # Workflow Methods
    
    async def voice_to_chat(
        self,
        audio_data: bytes,
        system_prompt: Optional[str] = None,
        model: str = "default",
    ) -> tuple[str, ChatResponse]:
        """Transcribe audio and send to LLM."""
        # Transcribe audio
        transcription = await self.transcribe(
            TranscriptionRequest(audio_data=audio_data)
        )
        
        # Build chat request
        messages = []
        if system_prompt:
            messages.append({"role": "system", "content": system_prompt})
        messages.append({"role": "user", "content": transcription.text})
        
        # Get chat response
        chat_response = await self.chat(
            ChatRequest(messages=messages, model=model)
        )
        
        return transcription.text, chat_response
    
    async def chat_to_voice(
        self,
        request: ChatRequest,
        voice: str = "default",
    ) -> tuple[ChatResponse, SynthesisResponse]:
        """Get chat response and synthesize to speech."""
        # Get chat response
        chat_response = await self.chat(request)
        
        # Synthesize response
        synthesis = await self.synthesize(
            SynthesisRequest(text=chat_response.message.content, voice=voice)
        )
        
        return chat_response, synthesis
    
    # Helper Methods
    
    def _ensure_service(self, service_type: ServiceType) -> None:
        """Ensure a service is available."""
        if not self._initialized:
            raise RuntimeError("Orchestrator not initialized. Call initialize() first.")
        
        if service_type not in self._services:
            raise RuntimeError(f"{service_type.value} service is not enabled")
    
    def is_service_available(self, service_type: ServiceType) -> bool:
        """Check if a service is available."""
        return service_type in self._services
    
    def get_service_status(self) -> dict[str, bool]:
        """Get status of all services."""
        return {
            service_type.value: service_type in self._services
            for service_type in ServiceType
        }
