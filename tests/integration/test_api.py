"""Integration tests for CogAI API."""

import pytest
from fastapi.testclient import TestClient
from unittest.mock import AsyncMock, patch, MagicMock

from cogai import __version__
from cogai.api.server import create_app
from cogai.models import (
    AttentionResponse,
    AttentionState,
    ChatMessage,
    ChatResponse,
    PredictionResponse,
    ProviderType,
    TranscriptionResponse,
)


@pytest.fixture
def client():
    """Create a test client."""
    app = create_app()
    
    # Mock the orchestrator
    mock_orchestrator = MagicMock()
    mock_orchestrator.get_service_status.return_value = {
        "speech": True,
        "attention": True,
        "prediction": True,
        "llm": True,
    }
    
    with patch("cogai.api.server._orchestrator", mock_orchestrator):
        with TestClient(app) as test_client:
            yield test_client, mock_orchestrator


@pytest.mark.integration
class TestHealthEndpoint:
    """Tests for health check endpoint."""
    
    def test_health_check(self, client):
        """Test health check returns OK."""
        test_client, mock_orch = client
        
        response = test_client.get("/health")
        
        assert response.status_code == 200
        data = response.json()
        assert data["status"] == "healthy"
        assert data["version"] == __version__


@pytest.mark.integration
class TestAttentionEndpoints:
    """Tests for attention API endpoints."""
    
    def test_get_attention(self, client):
        """Test getting attention state."""
        test_client, mock_orch = client
        
        mock_orch.get_attention_state = AsyncMock(
            return_value=AttentionResponse(
                state=AttentionState.LOOKING,
                confidence=0.9,
                timestamp=1234567890.0,
            )
        )
        
        response = test_client.get("/v1/attention")
        
        assert response.status_code == 200
        data = response.json()
        assert data["state"] == "looking"
        assert data["confidence"] == 0.9
    
    def test_start_monitoring(self, client):
        """Test starting attention monitoring."""
        test_client, mock_orch = client
        
        mock_orch.start_attention_monitoring = AsyncMock()
        
        response = test_client.post("/v1/attention/monitor/start")
        
        assert response.status_code == 200
        assert response.json()["status"] == "monitoring started"
    
    def test_stop_monitoring(self, client):
        """Test stopping attention monitoring."""
        test_client, mock_orch = client
        
        mock_orch.stop_attention_monitoring = AsyncMock()
        
        response = test_client.post("/v1/attention/monitor/stop")
        
        assert response.status_code == 200
        assert response.json()["status"] == "monitoring stopped"


@pytest.mark.integration
class TestPredictionEndpoints:
    """Tests for prediction API endpoints."""
    
    def test_predict(self, client):
        """Test prediction endpoint."""
        test_client, mock_orch = client
        
        mock_orch.predict = AsyncMock(
            return_value=PredictionResponse(
                predictions=[
                    {"package": "com.test.app", "name": "Test App", "score": 0.9},
                ],
                context="launcher",
                confidence=0.85,
            )
        )
        
        response = test_client.post(
            "/v1/predict",
            json={"context": "launcher", "max_results": 5},
        )
        
        assert response.status_code == 200
        data = response.json()
        assert data["context"] == "launcher"
        assert len(data["predictions"]) == 1


@pytest.mark.integration
class TestChatEndpoints:
    """Tests for chat API endpoints."""
    
    def test_chat_completions(self, client):
        """Test chat completions endpoint."""
        test_client, mock_orch = client
        
        mock_orch.chat = AsyncMock(
            return_value=ChatResponse(
                id="test-id",
                model="gpt-4o",
                provider=ProviderType.OPENAI,
                message=ChatMessage(role="assistant", content="Hello!"),
                finish_reason="stop",
                usage={"prompt_tokens": 10, "completion_tokens": 5},
                created=1234567890.0,
            )
        )
        
        response = test_client.post(
            "/v1/chat/completions",
            json={
                "messages": [{"role": "user", "content": "Hi"}],
                "model": "gpt-4o",
            },
        )
        
        assert response.status_code == 200
        data = response.json()
        assert data["model"] == "gpt-4o"
        assert data["message"]["content"] == "Hello!"
    
    def test_list_models(self, client):
        """Test list models endpoint."""
        test_client, mock_orch = client
        
        mock_orch.list_models = MagicMock(
            return_value=[
                {
                    "id": "gpt-4o",
                    "provider": "openai",
                    "context_length": 128000,
                    "price_input": 5.0,
                    "price_output": 15.0,
                },
            ]
        )
        
        response = test_client.get("/v1/models")
        
        assert response.status_code == 200
        data = response.json()
        assert "models" in data
        assert len(data["models"]) == 1
        assert data["models"][0]["id"] == "gpt-4o"


@pytest.mark.integration
class TestSpeechEndpoints:
    """Tests for speech API endpoints."""
    
    def test_transcribe_audio(self, client, sample_audio_data: bytes):
        """Test audio transcription endpoint."""
        test_client, mock_orch = client
        
        mock_orch.transcribe = AsyncMock(
            return_value=TranscriptionResponse(
                text="Hello world",
                language="en",
                confidence=0.95,
            )
        )
        
        response = test_client.post(
            "/v1/speech/transcribe",
            files={"file": ("test.wav", sample_audio_data, "audio/wav")},
            data={"language": "en"},
        )
        
        assert response.status_code == 200
        data = response.json()
        assert data["text"] == "Hello world"
        assert data["language"] == "en"


@pytest.mark.integration
class TestWorkflowEndpoints:
    """Tests for workflow API endpoints."""
    
    def test_voice_to_chat(self, client, sample_audio_data: bytes):
        """Test voice to chat workflow endpoint."""
        test_client, mock_orch = client
        
        mock_orch.voice_to_chat = AsyncMock(
            return_value=(
                "Hello",
                ChatResponse(
                    id="test",
                    model="gpt-4o",
                    provider=ProviderType.OPENAI,
                    message=ChatMessage(role="assistant", content="Hi!"),
                    created=1234567890.0,
                ),
            )
        )
        
        response = test_client.post(
            "/v1/workflows/voice-to-chat",
            files={"file": ("test.wav", sample_audio_data, "audio/wav")},
        )
        
        assert response.status_code == 200
        data = response.json()
        assert data["transcription"] == "Hello"
        assert data["response"]["message"]["content"] == "Hi!"
