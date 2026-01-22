"""Unit tests for CogAI configuration."""

import json
import os
import tempfile
from pathlib import Path

import pytest

from cogai.core.config import Config, LLMProviderConfig, load_config, save_config
from cogai.models import ModelConfig, ProviderType, ServiceConfig, ServiceType


@pytest.mark.unit
class TestConfig:
    """Tests for Config class."""
    
    def test_default_config_creation(self):
        """Test creating a default configuration."""
        config = Config.default()
        
        assert config is not None
        assert ServiceType.SPEECH in config.services
        assert ServiceType.LLM in config.services
        assert ProviderType.OPENAI in config.llm_providers
    
    def test_config_services(self):
        """Test service configuration."""
        config = Config.default()
        
        speech_config = config.services.get(ServiceType.SPEECH)
        assert speech_config is not None
        assert speech_config.enabled is True
        assert speech_config.timeout_seconds == 60.0
    
    def test_config_llm_providers(self):
        """Test LLM provider configuration."""
        config = Config.default()
        
        openai_config = config.llm_providers.get(ProviderType.OPENAI)
        assert openai_config is not None
        assert openai_config.provider == ProviderType.OPENAI
        assert len(openai_config.models) > 0
    
    def test_config_model_dir(self):
        """Test model directory configuration."""
        config = Config.default()
        
        assert config.model_dir == "./models"
        assert config.cache_dir == "./cache"
    
    def test_config_api_settings(self):
        """Test API configuration."""
        config = Config.default()
        
        assert config.api_host == "0.0.0.0"
        assert config.api_port == 8080
        assert config.api_workers == 4


@pytest.mark.unit
class TestLLMProviderConfig:
    """Tests for LLMProviderConfig class."""
    
    def test_provider_config_creation(self):
        """Test creating a provider config."""
        config = LLMProviderConfig(
            provider=ProviderType.OPENAI,
            api_key="test-key",
            api_base="https://api.openai.com/v1",
            models=[
                ModelConfig(
                    provider=ProviderType.OPENAI,
                    model_id="gpt-4o",
                    context_length=128000,
                )
            ],
        )
        
        assert config.provider == ProviderType.OPENAI
        assert config.api_key == "test-key"
        assert len(config.models) == 1
    
    def test_provider_config_defaults(self):
        """Test provider config defaults."""
        config = LLMProviderConfig(provider=ProviderType.OPENAI)
        
        assert config.api_key is None
        assert config.api_base is None
        assert config.enabled is True
        assert len(config.models) == 0


@pytest.mark.unit
class TestConfigPersistence:
    """Tests for configuration persistence."""
    
    def test_save_and_load_config(self):
        """Test saving and loading configuration."""
        config = Config.default()
        
        with tempfile.NamedTemporaryFile(
            mode="w", suffix=".json", delete=False
        ) as f:
            config_path = f.name
        
        try:
            save_config(config, config_path)
            loaded_config = load_config(config_path)
            
            assert loaded_config.api_port == config.api_port
            assert loaded_config.log_level == config.log_level
        finally:
            os.unlink(config_path)
    
    def test_load_nonexistent_config(self):
        """Test loading from nonexistent path returns default."""
        config = load_config("/nonexistent/path/config.json")
        
        assert config is not None
        assert ServiceType.SPEECH in config.services
    
    def test_config_json_serialization(self):
        """Test configuration JSON serialization."""
        config = Config.default()
        
        # Should not raise
        json_str = json.dumps(config.model_dump(), default=str)
        assert json_str is not None
        
        # Should be valid JSON
        parsed = json.loads(json_str)
        assert "services" in parsed
        assert "llm_providers" in parsed


@pytest.mark.unit
class TestConfigEnvironment:
    """Tests for environment-based configuration."""
    
    def test_api_key_from_env(self, monkeypatch):
        """Test API key loading from environment."""
        monkeypatch.setenv("OPENAI_API_KEY", "env-test-key")
        
        config = Config.default()
        openai_config = config.llm_providers.get(ProviderType.OPENAI)
        
        assert openai_config.api_key == "env-test-key"
    
    def test_api_base_from_env(self, monkeypatch):
        """Test API base URL from environment."""
        monkeypatch.setenv("OPENAI_API_BASE", "https://custom.api.com/v1")
        
        config = Config.default()
        openai_config = config.llm_providers.get(ProviderType.OPENAI)
        
        assert openai_config.api_base == "https://custom.api.com/v1"
    
    def test_ollama_host_from_env(self, monkeypatch):
        """Test Ollama host from environment."""
        monkeypatch.setenv("OLLAMA_HOST", "http://192.168.1.100:11434")
        
        config = Config.default()
        ollama_config = config.llm_providers.get(ProviderType.OLLAMA)
        
        assert ollama_config.api_base == "http://192.168.1.100:11434"
