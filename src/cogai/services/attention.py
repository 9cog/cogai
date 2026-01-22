"""Attention service for user presence and gaze detection."""

import asyncio
import logging
import time
from pathlib import Path
from typing import Any, Callable, Optional

from cogai.core.config import Config
from cogai.models import AttentionResponse, AttentionState

logger = logging.getLogger(__name__)


class AttentionService:
    """Service for detecting user attention, gaze, and proximity.
    
    This service abstracts the attention detection capabilities from
    Google Android System Intelligence, providing:
    - User presence detection
    - Gaze direction tracking
    - Proximity detection
    - Ambient detection
    """
    
    def __init__(self, config: Config):
        """Initialize the attention service."""
        self.config = config
        self._gaze_model = None
        self._monitoring = False
        self._callbacks: list[Callable[[AttentionResponse], None]] = []
        self._monitor_task: Optional[asyncio.Task] = None
        self._last_state = AttentionState.UNKNOWN
    
    async def initialize(self) -> None:
        """Initialize the attention service and load models."""
        model_dir = Path(self.config.model_dir)
        gaze_model = model_dir / "gazexnet_v1_1.tflite"
        
        if gaze_model.exists():
            logger.info(f"Loading gaze detection model from {gaze_model}")
            # In production, this would load the TFLite model
            self._gaze_model = True
        else:
            logger.warning("Gaze detection model not found, using fallback")
    
    async def shutdown(self) -> None:
        """Shutdown the attention service."""
        await self.stop_monitoring()
        self._gaze_model = None
        logger.info("Attention service shut down")
    
    async def get_state(self) -> AttentionResponse:
        """Get the current attention state.
        
        Returns:
            AttentionResponse with current attention state
        """
        # In production, this would query the actual attention detection system
        # For now, return a simulated state
        
        state = await self._detect_attention()
        
        return AttentionResponse(
            state=state,
            confidence=0.9,
            gaze_direction=await self._get_gaze_direction(),
            proximity_distance=await self._get_proximity(),
            timestamp=time.time(),
        )
    
    async def start_monitoring(self) -> None:
        """Start continuous attention monitoring."""
        if self._monitoring:
            logger.warning("Attention monitoring already active")
            return
        
        self._monitoring = True
        self._monitor_task = asyncio.create_task(self._monitor_loop())
        logger.info("Attention monitoring started")
    
    async def stop_monitoring(self) -> None:
        """Stop attention monitoring."""
        self._monitoring = False
        if self._monitor_task:
            self._monitor_task.cancel()
            try:
                await self._monitor_task
            except asyncio.CancelledError:
                pass
            self._monitor_task = None
        logger.info("Attention monitoring stopped")
    
    def add_callback(self, callback: Callable[[AttentionResponse], None]) -> None:
        """Add a callback for attention state changes."""
        self._callbacks.append(callback)
    
    def remove_callback(self, callback: Callable[[AttentionResponse], None]) -> None:
        """Remove a callback."""
        if callback in self._callbacks:
            self._callbacks.remove(callback)
    
    async def _monitor_loop(self) -> None:
        """Main monitoring loop."""
        while self._monitoring:
            try:
                response = await self.get_state()
                
                # Notify callbacks if state changed
                if response.state != self._last_state:
                    self._last_state = response.state
                    for callback in self._callbacks:
                        try:
                            callback(response)
                        except Exception as e:
                            logger.error(f"Callback error: {e}")
                
                await asyncio.sleep(0.1)  # 10 Hz monitoring rate
                
            except asyncio.CancelledError:
                break
            except Exception as e:
                logger.error(f"Monitoring error: {e}")
                await asyncio.sleep(1.0)
    
    async def _detect_attention(self) -> AttentionState:
        """Detect current attention state using camera/sensors."""
        # Placeholder - in production, this would use the actual detection system
        # Simulating attention detection based on time
        
        if self._gaze_model:
            # Simulate gaze-based detection
            import random
            states = [
                AttentionState.LOOKING,
                AttentionState.LOOKING,
                AttentionState.LOOKING,
                AttentionState.NOT_LOOKING,
                AttentionState.PRESENT,
            ]
            return random.choice(states)
        
        return AttentionState.PRESENT
    
    async def _get_gaze_direction(self) -> Optional[tuple[float, float]]:
        """Get the current gaze direction (x, y) in normalized coordinates."""
        if not self._gaze_model:
            return None
        
        # Placeholder - in production, this would use the gaze model
        import random
        return (random.uniform(-1, 1), random.uniform(-1, 1))
    
    async def _get_proximity(self) -> Optional[float]:
        """Get the current proximity distance in meters."""
        # Placeholder - in production, this would use proximity sensors
        import random
        return random.uniform(0.3, 2.0)
    
    def is_user_present(self) -> bool:
        """Quick check if user is present."""
        return self._last_state in [
            AttentionState.PRESENT,
            AttentionState.LOOKING,
            AttentionState.NEAR,
        ]
    
    def is_user_looking(self) -> bool:
        """Quick check if user is looking at the screen."""
        return self._last_state == AttentionState.LOOKING
