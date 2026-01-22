"""Unit tests for CogAI services."""

import pytest
from unittest.mock import AsyncMock, MagicMock, patch

from cogai.core.config import Config
from cogai.models import (
    AttentionResponse,
    AttentionState,
    ChatMessage,
    ChatRequest,
    ChatResponse,
    PredictionRequest,
    PredictionResponse,
    ProviderType,
    SynthesisRequest,
    TranscriptionRequest,
)
from cogai.services.attention import AttentionService
from cogai.services.prediction import PredictionService
from cogai.services.speech import SpeechService


@pytest.mark.unit
class TestSpeechService:
    """Tests for SpeechService."""
    
    @pytest.fixture
    def speech_service(self, test_config: Config) -> SpeechService:
        """Create a speech service for testing."""
        return SpeechService(test_config)
    
    @pytest.mark.asyncio
    async def test_service_initialization(self, speech_service: SpeechService):
        """Test speech service initialization."""
        await speech_service.initialize()
        # Should not raise
        await speech_service.shutdown()
    
    @pytest.mark.asyncio
    async def test_transcribe_requires_audio(self, speech_service: SpeechService):
        """Test transcription requires audio data."""
        request = TranscriptionRequest()
        
        with pytest.raises(ValueError, match="No audio data provided"):
            await speech_service.transcribe(request)
    
    @pytest.mark.asyncio
    async def test_transcribe_with_file_path(
        self, speech_service: SpeechService, tmp_path
    ):
        """Test transcription with file path."""
        # Create a test audio file
        audio_file = tmp_path / "test.wav"
        audio_file.write_bytes(b"RIFF" + b"\x00" * 100)
        
        request = TranscriptionRequest(
            audio_file_path=str(audio_file),
            model="local",
        )
        
        result = await speech_service.transcribe(request)
        assert result.text is not None
        assert result.language == "en"
    
    @pytest.mark.asyncio
    async def test_transcribe_file_not_found(self, speech_service: SpeechService):
        """Test transcription with nonexistent file."""
        request = TranscriptionRequest(
            audio_file_path="/nonexistent/file.wav",
        )
        
        with pytest.raises(FileNotFoundError):
            await speech_service.transcribe(request)


@pytest.mark.unit
class TestAttentionService:
    """Tests for AttentionService."""
    
    @pytest.fixture
    def attention_service(self, test_config: Config) -> AttentionService:
        """Create an attention service for testing."""
        return AttentionService(test_config)
    
    @pytest.mark.asyncio
    async def test_service_initialization(self, attention_service: AttentionService):
        """Test attention service initialization."""
        await attention_service.initialize()
        await attention_service.shutdown()
    
    @pytest.mark.asyncio
    async def test_get_state(self, attention_service: AttentionService):
        """Test getting attention state."""
        result = await attention_service.get_state()
        
        assert isinstance(result, AttentionResponse)
        assert result.state in AttentionState
        assert 0 <= result.confidence <= 1
        assert result.timestamp > 0
    
    @pytest.mark.asyncio
    async def test_monitoring_lifecycle(self, attention_service: AttentionService):
        """Test attention monitoring start/stop."""
        await attention_service.start_monitoring()
        assert attention_service._monitoring is True
        
        await attention_service.stop_monitoring()
        assert attention_service._monitoring is False
    
    def test_callback_management(self, attention_service: AttentionService):
        """Test callback add/remove."""
        callback = MagicMock()
        
        attention_service.add_callback(callback)
        assert callback in attention_service._callbacks
        
        attention_service.remove_callback(callback)
        assert callback not in attention_service._callbacks
    
    def test_is_user_present(self, attention_service: AttentionService):
        """Test user presence check."""
        attention_service._last_state = AttentionState.PRESENT
        assert attention_service.is_user_present() is True
        
        attention_service._last_state = AttentionState.ABSENT
        assert attention_service.is_user_present() is False
    
    def test_is_user_looking(self, attention_service: AttentionService):
        """Test user looking check."""
        attention_service._last_state = AttentionState.LOOKING
        assert attention_service.is_user_looking() is True
        
        attention_service._last_state = AttentionState.NOT_LOOKING
        assert attention_service.is_user_looking() is False


@pytest.mark.unit
class TestPredictionService:
    """Tests for PredictionService."""
    
    @pytest.fixture
    def prediction_service(self, test_config: Config) -> PredictionService:
        """Create a prediction service for testing."""
        return PredictionService(test_config)
    
    @pytest.mark.asyncio
    async def test_service_initialization(self, prediction_service: PredictionService):
        """Test prediction service initialization."""
        await prediction_service.initialize()
        assert prediction_service._model_loaded is True
        
        await prediction_service.shutdown()
        assert prediction_service._model_loaded is False
    
    @pytest.mark.asyncio
    async def test_predict_launcher_context(self, prediction_service: PredictionService):
        """Test predictions for launcher context."""
        request = PredictionRequest(context="launcher", max_results=3)
        
        result = await prediction_service.predict(request)
        
        assert isinstance(result, PredictionResponse)
        assert result.context == "launcher"
        assert len(result.predictions) <= 3
    
    @pytest.mark.asyncio
    async def test_predict_share_context(self, prediction_service: PredictionService):
        """Test predictions for share context."""
        request = PredictionRequest(context="share", max_results=5)
        
        result = await prediction_service.predict(request)
        
        assert result.context == "share"
        assert len(result.predictions) > 0
    
    @pytest.mark.asyncio
    async def test_record_event(self, prediction_service: PredictionService):
        """Test event recording."""
        await prediction_service.record_event(
            event_type="launch",
            target="com.test.app",
            context="launcher",
        )
        
        assert len(prediction_service._usage_history) == 1
        assert prediction_service._usage_history[0]["type"] == "launch"
    
    def test_usage_stats_empty(self, prediction_service: PredictionService):
        """Test usage stats when empty."""
        stats = prediction_service.get_usage_stats()
        
        assert stats["total_events"] == 0
    
    @pytest.mark.asyncio
    async def test_usage_stats_with_events(self, prediction_service: PredictionService):
        """Test usage stats with recorded events."""
        await prediction_service.record_event("launch", "app1")
        await prediction_service.record_event("launch", "app2")
        await prediction_service.record_event("share", "app3")
        
        stats = prediction_service.get_usage_stats()
        
        assert stats["total_events"] == 3
        assert stats["event_types"]["launch"] == 2
        assert stats["event_types"]["share"] == 1
