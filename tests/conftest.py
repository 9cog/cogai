"""Pytest configuration and fixtures for CogAI tests."""

import asyncio
import os
from pathlib import Path
from typing import AsyncGenerator, Generator

import pytest
import pytest_asyncio

from cogai.core import Config, Orchestrator
from cogai.models import ProviderType


@pytest.fixture(scope="session")
def event_loop() -> Generator[asyncio.AbstractEventLoop, None, None]:
    """Create an event loop for the test session."""
    loop = asyncio.new_event_loop()
    yield loop
    loop.close()


@pytest.fixture
def test_config() -> Config:
    """Create a test configuration."""
    return Config(
        services={
            "speech": {"service_type": "speech", "enabled": True},
            "attention": {"service_type": "attention", "enabled": True},
            "prediction": {"service_type": "prediction", "enabled": True},
            "llm": {"service_type": "llm", "enabled": True, "default_provider": "openai"},
        },
        llm_providers={
            ProviderType.OPENAI: {
                "provider": ProviderType.OPENAI,
                "api_key": os.environ.get("OPENAI_API_KEY", "test-key"),
                "api_base": "https://api.openai.com/v1",
                "models": [
                    {
                        "provider": ProviderType.OPENAI,
                        "model_id": "gpt-4o-mini",
                        "context_length": 128000,
                        "max_output_tokens": 16000,
                    }
                ],
                "enabled": True,
            },
        },
        model_dir=str(Path(__file__).parent / "fixtures" / "models"),
        cache_dir=str(Path(__file__).parent / "fixtures" / "cache"),
    )


@pytest_asyncio.fixture
async def orchestrator(test_config: Config) -> AsyncGenerator[Orchestrator, None]:
    """Create and initialize an orchestrator for testing."""
    orch = Orchestrator(test_config)
    await orch.initialize()
    yield orch
    await orch.shutdown()


@pytest.fixture
def sample_audio_data() -> bytes:
    """Generate sample audio data for testing."""
    # Generate a simple WAV header with silence
    # This is a minimal valid WAV file
    import struct
    
    sample_rate = 16000
    num_samples = sample_rate  # 1 second of audio
    num_channels = 1
    bits_per_sample = 16
    
    # WAV header
    header = b"RIFF"
    header += struct.pack("<I", 36 + num_samples * num_channels * bits_per_sample // 8)
    header += b"WAVE"
    header += b"fmt "
    header += struct.pack("<I", 16)  # Subchunk1Size
    header += struct.pack("<H", 1)   # AudioFormat (PCM)
    header += struct.pack("<H", num_channels)
    header += struct.pack("<I", sample_rate)
    header += struct.pack("<I", sample_rate * num_channels * bits_per_sample // 8)
    header += struct.pack("<H", num_channels * bits_per_sample // 8)
    header += struct.pack("<H", bits_per_sample)
    header += b"data"
    header += struct.pack("<I", num_samples * num_channels * bits_per_sample // 8)
    
    # Silent audio data
    audio_data = bytes(num_samples * num_channels * bits_per_sample // 8)
    
    return header + audio_data


@pytest.fixture
def sample_text() -> str:
    """Sample text for testing."""
    return "Hello, this is a test message for the CogAI system."


@pytest.fixture
def sample_chat_messages() -> list[dict]:
    """Sample chat messages for testing."""
    return [
        {"role": "system", "content": "You are a helpful assistant."},
        {"role": "user", "content": "What is 2 + 2?"},
    ]


# Markers for different test types
def pytest_configure(config):
    """Configure pytest markers."""
    config.addinivalue_line("markers", "unit: Unit tests")
    config.addinivalue_line("markers", "integration: Integration tests")
    config.addinivalue_line("markers", "e2e: End-to-end tests")
    config.addinivalue_line("markers", "slow: Slow tests")
    config.addinivalue_line("markers", "requires_api_key: Tests requiring API keys")
