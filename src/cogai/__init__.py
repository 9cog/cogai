"""CogAI - Cognitive AI System.

A unified interface for speech, attention, prediction, and LLM services,
integrating capabilities from Google Android System Intelligence and
CrossTalk multi-provider LLM gateway.
"""

__version__ = "0.1.0"
__author__ = "CogPy Team"

from cogai.core import Config, Orchestrator, load_config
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

__all__ = [
    # Version
    "__version__",
    # Core
    "Config",
    "Orchestrator",
    "load_config",
    # Types
    "ServiceType",
    "ProviderType",
    "AttentionState",
    # Models
    "ModelConfig",
    "ServiceConfig",
    "TranscriptionRequest",
    "TranscriptionResponse",
    "SynthesisRequest",
    "SynthesisResponse",
    "AttentionResponse",
    "PredictionRequest",
    "PredictionResponse",
    "ChatMessage",
    "ChatRequest",
    "ChatResponse",
]
