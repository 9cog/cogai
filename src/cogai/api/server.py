"""CogAI REST API Server."""

import asyncio
import logging
from contextlib import asynccontextmanager
from typing import Any, Optional

from fastapi import FastAPI, HTTPException, UploadFile, File, Query
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import StreamingResponse
from pydantic import BaseModel

from cogai import __version__
from cogai.core import Config, Orchestrator, load_config
from cogai.models import (
    AttentionResponse,
    ChatMessage,
    ChatRequest,
    ChatResponse,
    PredictionRequest,
    PredictionResponse,
    ProviderType,
    SynthesisRequest,
    SynthesisResponse,
    TranscriptionRequest,
    TranscriptionResponse,
)

logger = logging.getLogger(__name__)

# Global orchestrator instance
_orchestrator: Optional[Orchestrator] = None


@asynccontextmanager
async def lifespan(app: FastAPI):
    """Application lifespan manager."""
    global _orchestrator
    
    # Startup
    logger.info("Starting CogAI API server...")
    config = load_config()
    _orchestrator = Orchestrator(config)
    await _orchestrator.initialize()
    logger.info("CogAI API server started")
    
    yield
    
    # Shutdown
    logger.info("Shutting down CogAI API server...")
    if _orchestrator:
        await _orchestrator.shutdown()
    logger.info("CogAI API server stopped")


def create_app() -> FastAPI:
    """Create the FastAPI application."""
    app = FastAPI(
        title="CogAI API",
        description="Cognitive AI System - Unified API for speech, attention, prediction, and LLM services",
        version=__version__,
        lifespan=lifespan,
    )
    
    # Add CORS middleware
    app.add_middleware(
        CORSMiddleware,
        allow_origins=["*"],
        allow_credentials=True,
        allow_methods=["*"],
        allow_headers=["*"],
    )
    
    # Register routes
    register_routes(app)
    
    return app


def register_routes(app: FastAPI):
    """Register API routes."""
    
    # Health check
    @app.get("/health")
    async def health_check():
        """Health check endpoint."""
        return {
            "status": "healthy",
            "version": __version__,
            "services": _orchestrator.get_service_status() if _orchestrator else {},
        }
    
    # Speech endpoints
    @app.post("/v1/speech/transcribe", response_model=TranscriptionResponse)
    async def transcribe_audio(
        file: UploadFile = File(...),
        language: str = Query("en", description="Language code"),
        model: str = Query("default", description="Model to use"),
    ):
        """Transcribe audio to text."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        audio_data = await file.read()
        
        try:
            result = await _orchestrator.transcribe(
                TranscriptionRequest(
                    audio_data=audio_data,
                    language=language,
                    model=model,
                )
            )
            return result
        except Exception as e:
            logger.error(f"Transcription error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    @app.post("/v1/speech/synthesize")
    async def synthesize_speech(request: SynthesisRequest):
        """Synthesize text to speech."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            result = await _orchestrator.synthesize(request)
            return StreamingResponse(
                iter([result.audio_data]),
                media_type=f"audio/{result.format}",
                headers={
                    "Content-Disposition": f"attachment; filename=speech.{result.format}",
                    "X-Duration-Seconds": str(result.duration_seconds),
                },
            )
        except Exception as e:
            logger.error(f"Synthesis error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    # Attention endpoints
    @app.get("/v1/attention", response_model=AttentionResponse)
    async def get_attention():
        """Get current attention state."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            return await _orchestrator.get_attention_state()
        except Exception as e:
            logger.error(f"Attention error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    @app.post("/v1/attention/monitor/start")
    async def start_attention_monitoring():
        """Start attention monitoring."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            await _orchestrator.start_attention_monitoring()
            return {"status": "monitoring started"}
        except Exception as e:
            logger.error(f"Attention monitoring error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    @app.post("/v1/attention/monitor/stop")
    async def stop_attention_monitoring():
        """Stop attention monitoring."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            await _orchestrator.stop_attention_monitoring()
            return {"status": "monitoring stopped"}
        except Exception as e:
            logger.error(f"Attention monitoring error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    # Prediction endpoints
    @app.post("/v1/predict", response_model=PredictionResponse)
    async def predict(request: PredictionRequest):
        """Get predictions."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            return await _orchestrator.predict(request)
        except Exception as e:
            logger.error(f"Prediction error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    # Chat endpoints
    @app.post("/v1/chat/completions", response_model=ChatResponse)
    async def chat_completions(request: ChatRequest):
        """Complete a chat request."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            if request.stream:
                async def generate():
                    async for chunk in _orchestrator.chat_stream(request):
                        yield f"data: {chunk}\n\n"
                    yield "data: [DONE]\n\n"
                
                return StreamingResponse(
                    generate(),
                    media_type="text/event-stream",
                )
            else:
                return await _orchestrator.chat(request)
        except Exception as e:
            logger.error(f"Chat error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    @app.get("/v1/models")
    async def list_models(
        provider: Optional[str] = Query(None, description="Filter by provider"),
    ):
        """List available models."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            provider_type = ProviderType(provider) if provider else None
            return {"models": _orchestrator.list_models(provider_type)}
        except Exception as e:
            logger.error(f"List models error: {e}")
            raise HTTPException(status_code=500, detail=str(e))
    
    # Workflow endpoints
    @app.post("/v1/workflows/voice-to-chat")
    async def voice_to_chat(
        file: UploadFile = File(...),
        system_prompt: Optional[str] = Query(None),
        model: str = Query("default"),
    ):
        """Transcribe audio and send to LLM."""
        if not _orchestrator:
            raise HTTPException(status_code=503, detail="Service not initialized")
        
        try:
            audio_data = await file.read()
            transcription, chat_response = await _orchestrator.voice_to_chat(
                audio_data, system_prompt, model
            )
            return {
                "transcription": transcription,
                "response": chat_response,
            }
        except Exception as e:
            logger.error(f"Voice to chat error: {e}")
            raise HTTPException(status_code=500, detail=str(e))


def run_server(
    host: str = "0.0.0.0",
    port: int = 8080,
    workers: int = 4,
    reload: bool = False,
):
    """Run the API server."""
    import uvicorn
    
    uvicorn.run(
        "cogai.api.server:create_app",
        host=host,
        port=port,
        workers=workers,
        reload=reload,
        factory=True,
    )


# Create app instance for uvicorn
app = create_app()
