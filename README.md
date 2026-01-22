# CogAI - Cognitive AI System

[![CI](https://github.com/cogpy/cogai/actions/workflows/ci.yml/badge.svg)](https://github.com/cogpy/cogai/actions/workflows/ci.yml)
[![PyPI version](https://badge.fury.io/py/cogai.svg)](https://badge.fury.io/py/cogai)
[![Python 3.10+](https://img.shields.io/badge/python-3.10+-blue.svg)](https://www.python.org/downloads/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A unified interface for speech recognition, attention detection, app prediction, and multi-provider LLM services. CogAI integrates capabilities inspired by Google Android System Intelligence and CrossTalk multi-provider gateway into a cohesive, extensible platform.

## Features

- **Speech Services**: Unified interface for speech-to-text and text-to-speech
  - Local transcription with SODA-like engine
  - Cloud transcription via OpenAI Whisper
  - Multi-voice TTS synthesis

- **Attention Detection**: User presence and gaze tracking
  - Real-time attention state monitoring
  - Gaze direction estimation
  - Proximity detection

- **App Prediction**: Context-aware app and content suggestions
  - Time-based predictions
  - Usage pattern learning
  - Share target suggestions

- **LLM Gateway**: Multi-provider chat completions
  - OpenAI (GPT-4, GPT-4o, GPT-3.5)
  - Anthropic (Claude 3.5, Claude 3)
  - Groq (Llama 3, Mixtral)
  - Ollama (local models)
  - Streaming support

## Installation

### From PyPI

```bash
pip install cogai
```

### From Source

```bash
git clone https://github.com/cogpy/cogai.git
cd cogai
pip install -e ".[dev]"
```

### Using Docker

```bash
docker pull ghcr.io/cogpy/cogai:latest
docker run -p 8080:8080 -e OPENAI_API_KEY=your-key ghcr.io/cogpy/cogai:latest
```

## Quick Start

### CLI Usage

```bash
# Show version
cogai --version

# Initialize configuration
cogai config init

# Chat with LLM
cogai chat send "What is the capital of France?"

# List available models
cogai chat models

# Get attention status
cogai attention status

# Get app predictions
cogai predict apps

# Transcribe audio
cogai speech transcribe audio.wav

# Synthesize speech
cogai speech say "Hello world" --output hello.mp3
```

### Python API

```python
import asyncio
from cogai import Orchestrator, Config, load_config

async def main():
    # Load configuration
    config = load_config()
    
    # Initialize orchestrator
    orchestrator = Orchestrator(config)
    await orchestrator.initialize()
    
    try:
        # Chat with LLM
        from cogai.models import ChatRequest, ChatMessage
        
        response = await orchestrator.chat(ChatRequest(
            messages=[
                ChatMessage(role="user", content="Hello!")
            ],
            model="gpt-4o-mini",
        ))
        print(response.message.content)
        
        # Get attention state
        attention = await orchestrator.get_attention_state()
        print(f"Attention: {attention.state}")
        
        # Get predictions
        from cogai.models import PredictionRequest
        
        predictions = await orchestrator.predict(PredictionRequest(
            context="launcher",
            max_results=5,
        ))
        for pred in predictions.predictions:
            print(f"  {pred['name']}: {pred['score']:.2f}")
    
    finally:
        await orchestrator.shutdown()

asyncio.run(main())
```

### REST API

Start the API server:

```bash
cogai-server
# or
python -m cogai.api.server
```

API endpoints:

```bash
# Health check
curl http://localhost:8080/health

# Chat completion
curl -X POST http://localhost:8080/v1/chat/completions \
  -H "Content-Type: application/json" \
  -d '{"messages": [{"role": "user", "content": "Hello!"}]}'

# Get attention state
curl http://localhost:8080/v1/attention

# Get predictions
curl -X POST http://localhost:8080/v1/predict \
  -H "Content-Type: application/json" \
  -d '{"context": "launcher", "max_results": 5}'

# Transcribe audio
curl -X POST http://localhost:8080/v1/speech/transcribe \
  -F "file=@audio.wav"
```

## Configuration

CogAI looks for configuration in these locations:

1. `~/.cogai/config.json`
2. `/etc/cogai/config.json`
3. `./cogai.config.json`

Initialize a default configuration:

```bash
cogai config init
```

### Environment Variables

```bash
# LLM API Keys
export OPENAI_API_KEY=sk-...
export ANTHROPIC_API_KEY=sk-ant-...
export GROQ_API_KEY=gsk_...

# Ollama (for local models)
export OLLAMA_HOST=http://localhost:11434

# Custom OpenAI-compatible endpoint
export OPENAI_API_BASE=https://api.openai.com/v1
```

## Development

### Setup

```bash
# Clone repository
git clone https://github.com/cogpy/cogai.git
cd cogai

# Install in development mode
make install-dev

# Run linters
make lint

# Format code
make format
```

### Testing

```bash
# Run all tests
make test

# Run specific test types
make test-unit
make test-integration
make test-e2e

# Run with coverage
make coverage
```

### Building

```bash
# Build Python package
make build

# Build standalone binary
make build-binary

# Build Docker image
make docker
```

## Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Interface Layer                          │
│  ┌─────────────────────┐  ┌─────────────────────────────┐   │
│  │     REST API        │  │          CLI                │   │
│  └─────────────────────┘  └─────────────────────────────┘   │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                   Orchestration Layer                        │
│  ┌─────────────────────────────────────────────────────┐    │
│  │                 Core Orchestrator                    │    │
│  └─────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                Service Abstraction Layer                     │
│  ┌───────────┐ ┌───────────┐ ┌───────────┐ ┌───────────┐   │
│  │  Speech   │ │ Attention │ │Prediction │ │LLM Gateway│   │
│  └───────────┘ └───────────┘ └───────────┘ └───────────┘   │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                  Backend Service Layer                       │
│  ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────┐           │
│  │ OpenAI  │ │Anthropic│ │  Groq   │ │ Ollama  │ ...       │
│  └─────────┘ └─────────┘ └─────────┘ └─────────┘           │
└─────────────────────────────────────────────────────────────┘
```

## License

MIT License - see [LICENSE](LICENSE) for details.

## Contributing

Contributions are welcome! Please see [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

## Acknowledgments

- Google Android System Intelligence for speech and attention service inspiration
- CrossTalk for multi-provider LLM gateway patterns
- The PyTorch/Glow team for ML compiler infrastructure
- The GGML project for efficient tensor operations
