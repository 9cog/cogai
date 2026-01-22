"""Integration tests for CogAI Orchestrator."""

import pytest
from unittest.mock import AsyncMock, patch

from cogai.core import Config, Orchestrator
from cogai.models import (
    AttentionState,
    ChatMessage,
    ChatRequest,
    PredictionRequest,
    ProviderType,
    ServiceType,
    TranscriptionRequest,
)


@pytest.mark.integration
class TestOrchestratorLifecycle:
    """Tests for orchestrator lifecycle management."""
    
    @pytest.mark.asyncio
    async def test_initialize_and_shutdown(self, test_config: Config):
        """Test orchestrator initialization and shutdown."""
        orchestrator = Orchestrator(test_config)
        
        assert orchestrator._initialized is False
        
        await orchestrator.initialize()
        assert orchestrator._initialized is True
        assert len(orchestrator._services) > 0
        
        await orchestrator.shutdown()
        assert orchestrator._initialized is False
        assert len(orchestrator._services) == 0
    
    @pytest.mark.asyncio
    async def test_double_initialization(self, test_config: Config):
        """Test that double initialization is safe."""
        orchestrator = Orchestrator(test_config)
        
        await orchestrator.initialize()
        await orchestrator.initialize()  # Should not raise
        
        assert orchestrator._initialized is True
        
        await orchestrator.shutdown()
    
    @pytest.mark.asyncio
    async def test_service_status(self, orchestrator: Orchestrator):
        """Test getting service status."""
        status = orchestrator.get_service_status()
        
        assert isinstance(status, dict)
        assert "speech" in status
        assert "attention" in status
        assert "prediction" in status
        assert "llm" in status


@pytest.mark.integration
class TestOrchestratorServices:
    """Tests for orchestrator service methods."""
    
    @pytest.mark.asyncio
    async def test_attention_service(self, orchestrator: Orchestrator):
        """Test attention service through orchestrator."""
        result = await orchestrator.get_attention_state()
        
        assert result is not None
        assert result.state in AttentionState
        assert result.timestamp > 0
    
    @pytest.mark.asyncio
    async def test_prediction_service(self, orchestrator: Orchestrator):
        """Test prediction service through orchestrator."""
        request = PredictionRequest(context="launcher", max_results=3)
        
        result = await orchestrator.predict(request)
        
        assert result is not None
        assert result.context == "launcher"
        assert len(result.predictions) <= 3
    
    @pytest.mark.asyncio
    async def test_service_not_initialized_error(self, test_config: Config):
        """Test error when service not initialized."""
        orchestrator = Orchestrator(test_config)
        
        with pytest.raises(RuntimeError, match="not initialized"):
            await orchestrator.get_attention_state()
    
    @pytest.mark.asyncio
    async def test_disabled_service_error(self, test_config: Config):
        """Test error when accessing disabled service."""
        # Disable speech service
        test_config.services[ServiceType.SPEECH].enabled = False
        
        orchestrator = Orchestrator(test_config)
        await orchestrator.initialize()
        
        try:
            assert not orchestrator.is_service_available(ServiceType.SPEECH)
        finally:
            await orchestrator.shutdown()


@pytest.mark.integration
class TestOrchestratorWorkflows:
    """Tests for orchestrator workflow methods."""
    
    @pytest.mark.asyncio
    async def test_voice_to_chat_workflow(
        self, orchestrator: Orchestrator, sample_audio_data: bytes
    ):
        """Test voice to chat workflow."""
        # Mock the transcription and chat methods
        with patch.object(
            orchestrator._services[ServiceType.SPEECH],
            "transcribe",
            new_callable=AsyncMock,
        ) as mock_transcribe, patch.object(
            orchestrator._services[ServiceType.LLM],
            "chat",
            new_callable=AsyncMock,
        ) as mock_chat:
            from cogai.models import TranscriptionResponse, ChatResponse
            
            mock_transcribe.return_value = TranscriptionResponse(
                text="Hello world",
                language="en",
            )
            mock_chat.return_value = ChatResponse(
                id="test",
                model="gpt-4o",
                provider=ProviderType.OPENAI,
                message=ChatMessage(role="assistant", content="Hi there!"),
                created=1234567890.0,
            )
            
            transcription, response = await orchestrator.voice_to_chat(
                sample_audio_data,
                system_prompt="Be helpful",
            )
            
            assert transcription == "Hello world"
            assert response.message.content == "Hi there!"
            
            mock_transcribe.assert_called_once()
            mock_chat.assert_called_once()


@pytest.mark.integration
class TestOrchestratorModels:
    """Tests for orchestrator model management."""
    
    def test_list_models(self, orchestrator: Orchestrator):
        """Test listing available models."""
        models = orchestrator.list_models()
        
        assert isinstance(models, list)
        # Should have at least one model from default config
    
    def test_list_models_by_provider(self, orchestrator: Orchestrator):
        """Test listing models filtered by provider."""
        models = orchestrator.list_models(ProviderType.OPENAI)
        
        for model in models:
            assert model["provider"] == "openai"
