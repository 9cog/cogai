"""Configuration management for CogAI."""

import json
import os
from pathlib import Path
from typing import Any, Optional

from pydantic import BaseModel, Field

from cogai.models import ModelConfig, ProviderType, ServiceConfig, ServiceType


class LLMProviderConfig(BaseModel):
    """Configuration for an LLM provider."""
    provider: ProviderType
    api_key: Optional[str] = None
    api_base: Optional[str] = None
    models: list[ModelConfig] = Field(default_factory=list)
    enabled: bool = True


class Config(BaseModel):
    """Main configuration for CogAI."""
    
    # Service configurations
    services: dict[ServiceType, ServiceConfig] = Field(default_factory=dict)
    
    # LLM provider configurations
    llm_providers: dict[ProviderType, LLMProviderConfig] = Field(default_factory=dict)
    
    # Model directory for local models
    model_dir: str = "./models"
    
    # Cache directory
    cache_dir: str = "./cache"
    
    # Logging configuration
    log_level: str = "INFO"
    log_file: Optional[str] = None
    
    # API configuration
    api_host: str = "0.0.0.0"
    api_port: int = 8080
    api_workers: int = 4
    
    # Extra configuration
    extra: dict[str, Any] = Field(default_factory=dict)
    
    @classmethod
    def default(cls) -> "Config":
        """Create a default configuration."""
        return cls(
            services={
                ServiceType.SPEECH: ServiceConfig(
                    service_type=ServiceType.SPEECH,
                    enabled=True,
                    timeout_seconds=60.0,
                ),
                ServiceType.ATTENTION: ServiceConfig(
                    service_type=ServiceType.ATTENTION,
                    enabled=True,
                    timeout_seconds=5.0,
                ),
                ServiceType.PREDICTION: ServiceConfig(
                    service_type=ServiceType.PREDICTION,
                    enabled=True,
                    timeout_seconds=10.0,
                ),
                ServiceType.LLM: ServiceConfig(
                    service_type=ServiceType.LLM,
                    enabled=True,
                    default_provider=ProviderType.OPENAI,
                    timeout_seconds=120.0,
                ),
            },
            llm_providers={
                ProviderType.OPENAI: LLMProviderConfig(
                    provider=ProviderType.OPENAI,
                    api_key=os.environ.get("OPENAI_API_KEY"),
                    api_base=os.environ.get("OPENAI_API_BASE", "https://api.openai.com/v1"),
                    models=[
                        ModelConfig(
                            provider=ProviderType.OPENAI,
                            model_id="gpt-4o",
                            context_length=128000,
                            max_output_tokens=16000,
                            price_per_million_input=5.0,
                            price_per_million_output=15.0,
                        ),
                        ModelConfig(
                            provider=ProviderType.OPENAI,
                            model_id="gpt-4o-mini",
                            context_length=128000,
                            max_output_tokens=16000,
                            price_per_million_input=0.15,
                            price_per_million_output=0.6,
                        ),
                    ],
                ),
                ProviderType.ANTHROPIC: LLMProviderConfig(
                    provider=ProviderType.ANTHROPIC,
                    api_key=os.environ.get("ANTHROPIC_API_KEY"),
                    api_base="https://api.anthropic.com",
                    models=[
                        ModelConfig(
                            provider=ProviderType.ANTHROPIC,
                            model_id="claude-3-5-sonnet-20240620",
                            context_length=200000,
                            max_output_tokens=8192,
                            price_per_million_input=3.0,
                            price_per_million_output=15.0,
                        ),
                    ],
                ),
                ProviderType.GROQ: LLMProviderConfig(
                    provider=ProviderType.GROQ,
                    api_key=os.environ.get("GROQ_API_KEY"),
                    api_base="https://api.groq.com/openai/v1",
                    models=[
                        ModelConfig(
                            provider=ProviderType.GROQ,
                            model_id="llama3-70b-8192",
                            context_length=8192,
                            max_output_tokens=8192,
                            price_per_million_input=0.0,
                            price_per_million_output=0.0,
                            tokens_per_second=575.0,
                        ),
                    ],
                ),
                ProviderType.OLLAMA: LLMProviderConfig(
                    provider=ProviderType.OLLAMA,
                    api_base=os.environ.get("OLLAMA_HOST", "http://localhost:11434"),
                    models=[
                        ModelConfig(
                            provider=ProviderType.OLLAMA,
                            model_id="llama3.1",
                            context_length=8192,
                            max_output_tokens=2048,
                        ),
                    ],
                ),
            },
        )


def load_config(config_path: Optional[str] = None) -> Config:
    """Load configuration from file or environment."""
    if config_path and Path(config_path).exists():
        with open(config_path) as f:
            data = json.load(f)
        return Config(**data)
    
    # Check for config in standard locations
    standard_paths = [
        Path.home() / ".cogai" / "config.json",
        Path("/etc/cogai/config.json"),
        Path("./cogai.config.json"),
    ]
    
    for path in standard_paths:
        if path.exists():
            with open(path) as f:
                data = json.load(f)
            return Config(**data)
    
    # Return default configuration
    return Config.default()


def save_config(config: Config, config_path: str) -> None:
    """Save configuration to file."""
    path = Path(config_path)
    path.parent.mkdir(parents=True, exist_ok=True)
    
    with open(path, "w") as f:
        json.dump(config.model_dump(), f, indent=2, default=str)
