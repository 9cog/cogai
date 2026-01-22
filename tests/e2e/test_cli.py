"""End-to-end tests for CogAI CLI."""

import json
import os
import tempfile
from pathlib import Path
from unittest.mock import AsyncMock, patch

import pytest
from typer.testing import CliRunner

from cogai.cli.main import app


runner = CliRunner()


@pytest.mark.e2e
class TestCLIVersion:
    """Tests for CLI version command."""
    
    def test_version_flag(self):
        """Test --version flag."""
        result = runner.invoke(app, ["--version"])
        
        assert result.exit_code == 0
        assert "CogAI" in result.stdout
        assert "version" in result.stdout


@pytest.mark.e2e
class TestCLIConfig:
    """Tests for CLI config commands."""
    
    def test_config_init(self):
        """Test config init command."""
        with tempfile.TemporaryDirectory() as tmpdir:
            config_path = Path(tmpdir) / "config.json"
            
            result = runner.invoke(
                app, ["config", "init", "--output", str(config_path)]
            )
            
            assert result.exit_code == 0
            assert config_path.exists()
            
            # Verify it's valid JSON
            with open(config_path) as f:
                config = json.load(f)
            assert "services" in config
    
    def test_config_show(self):
        """Test config show command."""
        result = runner.invoke(app, ["config", "show"])
        
        assert result.exit_code == 0
        # Should output valid JSON
        output = result.stdout.strip()
        config = json.loads(output)
        assert "services" in config


@pytest.mark.e2e
class TestCLIChat:
    """Tests for CLI chat commands."""
    
    def test_chat_models(self):
        """Test chat models command."""
        result = runner.invoke(app, ["chat", "models"])
        
        assert result.exit_code == 0
        assert "Available Models" in result.stdout or "Model ID" in result.stdout
    
    def test_chat_send_mock(self):
        """Test chat send command with mocked orchestrator."""
        with patch("cogai.cli.main.get_orchestrator") as mock_get_orch:
            from cogai.models import ChatMessage, ChatResponse, ProviderType
            
            mock_orch = AsyncMock()
            mock_orch.initialize = AsyncMock()
            mock_orch.shutdown = AsyncMock()
            mock_orch.chat = AsyncMock(
                return_value=ChatResponse(
                    id="test",
                    model="gpt-4o",
                    provider=ProviderType.OPENAI,
                    message=ChatMessage(role="assistant", content="Test response"),
                    created=1234567890.0,
                )
            )
            mock_get_orch.return_value = mock_orch
            
            result = runner.invoke(app, ["chat", "send", "Hello"])
            
            assert result.exit_code == 0


@pytest.mark.e2e
class TestCLIAttention:
    """Tests for CLI attention commands."""
    
    def test_attention_status_mock(self):
        """Test attention status command with mocked orchestrator."""
        with patch("cogai.cli.main.get_orchestrator") as mock_get_orch:
            from cogai.models import AttentionResponse, AttentionState
            
            mock_orch = AsyncMock()
            mock_orch.initialize = AsyncMock()
            mock_orch.shutdown = AsyncMock()
            mock_orch.get_attention_state = AsyncMock(
                return_value=AttentionResponse(
                    state=AttentionState.LOOKING,
                    confidence=0.9,
                    timestamp=1234567890.0,
                )
            )
            mock_get_orch.return_value = mock_orch
            
            result = runner.invoke(app, ["attention", "status"])
            
            assert result.exit_code == 0
            assert "Attention Status" in result.stdout


@pytest.mark.e2e
class TestCLIPredict:
    """Tests for CLI predict commands."""
    
    def test_predict_apps_mock(self):
        """Test predict apps command with mocked orchestrator."""
        with patch("cogai.cli.main.get_orchestrator") as mock_get_orch:
            from cogai.models import PredictionResponse
            
            mock_orch = AsyncMock()
            mock_orch.initialize = AsyncMock()
            mock_orch.shutdown = AsyncMock()
            mock_orch.predict = AsyncMock(
                return_value=PredictionResponse(
                    predictions=[
                        {"package": "com.test.app", "name": "Test App", "score": 0.9},
                    ],
                    context="launcher",
                    confidence=0.85,
                )
            )
            mock_get_orch.return_value = mock_orch
            
            result = runner.invoke(app, ["predict", "apps"])
            
            assert result.exit_code == 0
            assert "App Predictions" in result.stdout


@pytest.mark.e2e
class TestCLISpeech:
    """Tests for CLI speech commands."""
    
    def test_speech_transcribe_file_not_found(self):
        """Test speech transcribe with nonexistent file."""
        result = runner.invoke(
            app, ["speech", "transcribe", "/nonexistent/file.wav"]
        )
        
        assert result.exit_code == 1
        assert "not found" in result.stdout.lower() or "error" in result.stdout.lower()
    
    def test_speech_say_mock(self):
        """Test speech say command with mocked orchestrator."""
        with patch("cogai.cli.main.get_orchestrator") as mock_get_orch:
            from cogai.models import SynthesisResponse
            
            mock_orch = AsyncMock()
            mock_orch.initialize = AsyncMock()
            mock_orch.shutdown = AsyncMock()
            mock_orch.synthesize = AsyncMock(
                return_value=SynthesisResponse(
                    audio_data=b"audio",
                    format="mp3",
                    duration_seconds=1.0,
                )
            )
            mock_get_orch.return_value = mock_orch
            
            result = runner.invoke(app, ["speech", "say", "Hello world"])
            
            assert result.exit_code == 0


@pytest.mark.e2e
@pytest.mark.requires_api_key
class TestCLILiveAPI:
    """Live API tests (require API keys)."""
    
    @pytest.mark.skipif(
        not os.environ.get("OPENAI_API_KEY"),
        reason="OPENAI_API_KEY not set",
    )
    def test_chat_send_live(self):
        """Test chat send with live API."""
        result = runner.invoke(
            app,
            [
                "chat", "send",
                "What is 2+2? Reply with just the number.",
                "--model", "gpt-4o-mini",
            ],
        )
        
        assert result.exit_code == 0
        assert "4" in result.stdout
