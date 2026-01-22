"""Unit tests for CogAI models."""

import pytest

from cogai.models import (
    AttentionResponse,
    AttentionState,
    ChatMessage,
    ChatRequest,
    ChatResponse,
    ModelConfig,
    PredictionRequest,
    PredictionResponse,
    ProviderType,
    ServiceConfig,
    ServiceType,
    SynthesisRequest,
    SynthesisResponse,
    TranscriptionRequest,
    TranscriptionResponse,
)


@pytest.mark.unit
class TestServiceTypes:
    """Tests for service type enums."""
    
    def test_service_types_exist(self):
        """Test that all service types are defined."""
        assert ServiceType.SPEECH == "speech"
        assert ServiceType.ATTENTION == "attention"
        assert ServiceType.PREDICTION == "prediction"
        assert ServiceType.LLM == "llm"
    
    def test_provider_types_exist(self):
        """Test that all provider types are defined."""
        assert ProviderType.OPENAI == "openai"
        assert ProviderType.ANTHROPIC == "anthropic"
        assert ProviderType.GROQ == "groq"
        assert ProviderType.OLLAMA == "ollama"


@pytest.mark.unit
class TestModelConfig:
    """Tests for ModelConfig."""
    
    def test_model_config_creation(self):
        """Test creating a model config."""
        config = ModelConfig(
            provider=ProviderType.OPENAI,
            model_id="gpt-4o",
            context_length=128000,
            max_output_tokens=16000,
        )
        
        assert config.provider == ProviderType.OPENAI
        assert config.model_id == "gpt-4o"
        assert config.context_length == 128000
        assert config.max_output_tokens == 16000
    
    def test_model_config_defaults(self):
        """Test model config default values."""
        config = ModelConfig(
            provider=ProviderType.OPENAI,
            model_id="test-model",
        )
        
        assert config.context_length == 4096
        assert config.max_output_tokens == 2048
        assert config.price_per_million_input == 0.0
        assert config.price_per_million_output == 0.0


@pytest.mark.unit
class TestTranscriptionModels:
    """Tests for transcription models."""
    
    def test_transcription_request_creation(self):
        """Test creating a transcription request."""
        request = TranscriptionRequest(
            audio_data=b"test audio",
            language="en",
            model="whisper-1",
        )
        
        assert request.audio_data == b"test audio"
        assert request.language == "en"
        assert request.model == "whisper-1"
    
    def test_transcription_request_defaults(self):
        """Test transcription request defaults."""
        request = TranscriptionRequest()
        
        assert request.language == "en"
        assert request.model == "default"
        assert request.enable_timestamps is False
    
    def test_transcription_response_creation(self):
        """Test creating a transcription response."""
        response = TranscriptionResponse(
            text="Hello world",
            language="en",
            confidence=0.95,
        )
        
        assert response.text == "Hello world"
        assert response.language == "en"
        assert response.confidence == 0.95


@pytest.mark.unit
class TestSynthesisModels:
    """Tests for synthesis models."""
    
    def test_synthesis_request_creation(self):
        """Test creating a synthesis request."""
        request = SynthesisRequest(
            text="Hello world",
            voice="alloy",
            language="en",
        )
        
        assert request.text == "Hello world"
        assert request.voice == "alloy"
        assert request.language == "en"
    
    def test_synthesis_request_defaults(self):
        """Test synthesis request defaults."""
        request = SynthesisRequest(text="Test")
        
        assert request.voice == "default"
        assert request.speed == 1.0
        assert request.pitch == 1.0
        assert request.output_format == "mp3"
    
    def test_synthesis_response_creation(self):
        """Test creating a synthesis response."""
        response = SynthesisResponse(
            audio_data=b"audio",
            format="mp3",
            duration_seconds=1.5,
        )
        
        assert response.audio_data == b"audio"
        assert response.format == "mp3"
        assert response.duration_seconds == 1.5


@pytest.mark.unit
class TestAttentionModels:
    """Tests for attention models."""
    
    def test_attention_states(self):
        """Test attention state enum values."""
        assert AttentionState.UNKNOWN == "unknown"
        assert AttentionState.PRESENT == "present"
        assert AttentionState.LOOKING == "looking"
        assert AttentionState.NOT_LOOKING == "not_looking"
    
    def test_attention_response_creation(self):
        """Test creating an attention response."""
        response = AttentionResponse(
            state=AttentionState.LOOKING,
            confidence=0.9,
            gaze_direction=(0.5, 0.3),
            proximity_distance=1.2,
            timestamp=1234567890.0,
        )
        
        assert response.state == AttentionState.LOOKING
        assert response.confidence == 0.9
        assert response.gaze_direction == (0.5, 0.3)
        assert response.proximity_distance == 1.2


@pytest.mark.unit
class TestPredictionModels:
    """Tests for prediction models."""
    
    def test_prediction_request_creation(self):
        """Test creating a prediction request."""
        request = PredictionRequest(
            context="launcher",
            max_results=5,
        )
        
        assert request.context == "launcher"
        assert request.max_results == 5
    
    def test_prediction_response_creation(self):
        """Test creating a prediction response."""
        response = PredictionResponse(
            predictions=[
                {"package": "com.test.app", "score": 0.9},
            ],
            context="launcher",
            confidence=0.85,
        )
        
        assert len(response.predictions) == 1
        assert response.context == "launcher"


@pytest.mark.unit
class TestChatModels:
    """Tests for chat models."""
    
    def test_chat_message_creation(self):
        """Test creating a chat message."""
        message = ChatMessage(
            role="user",
            content="Hello",
        )
        
        assert message.role == "user"
        assert message.content == "Hello"
    
    def test_chat_request_creation(self):
        """Test creating a chat request."""
        request = ChatRequest(
            messages=[
                ChatMessage(role="user", content="Hello"),
            ],
            model="gpt-4o",
            temperature=0.7,
        )
        
        assert len(request.messages) == 1
        assert request.model == "gpt-4o"
        assert request.temperature == 0.7
    
    def test_chat_request_defaults(self):
        """Test chat request defaults."""
        request = ChatRequest(
            messages=[ChatMessage(role="user", content="Test")],
        )
        
        assert request.model == "default"
        assert request.temperature == 0.7
        assert request.max_tokens == 2048
        assert request.stream is False
    
    def test_chat_response_creation(self):
        """Test creating a chat response."""
        response = ChatResponse(
            id="test-id",
            model="gpt-4o",
            provider=ProviderType.OPENAI,
            message=ChatMessage(role="assistant", content="Hello!"),
            finish_reason="stop",
            usage={"prompt_tokens": 10, "completion_tokens": 5},
            created=1234567890.0,
        )
        
        assert response.id == "test-id"
        assert response.model == "gpt-4o"
        assert response.message.content == "Hello!"
        assert response.usage["prompt_tokens"] == 10
