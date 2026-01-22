"""CogAI Command Line Interface."""

import asyncio
import json
import sys
from pathlib import Path
from typing import Optional

import typer
from rich.console import Console
from rich.panel import Panel
from rich.table import Table
from rich.progress import Progress, SpinnerColumn, TextColumn

from cogai import __version__
from cogai.core import Config, Orchestrator, load_config
from cogai.models import (
    ChatMessage,
    ChatRequest,
    PredictionRequest,
    ProviderType,
    SynthesisRequest,
    TranscriptionRequest,
)

app = typer.Typer(
    name="cogai",
    help="CogAI - Cognitive AI System CLI",
    add_completion=False,
)
console = Console()

# Sub-commands
speech_app = typer.Typer(help="Speech recognition and synthesis commands")
attention_app = typer.Typer(help="Attention detection commands")
predict_app = typer.Typer(help="Prediction commands")
chat_app = typer.Typer(help="LLM chat commands")
config_app = typer.Typer(help="Configuration commands")

app.add_typer(speech_app, name="speech")
app.add_typer(attention_app, name="attention")
app.add_typer(predict_app, name="predict")
app.add_typer(chat_app, name="chat")
app.add_typer(config_app, name="config")


def get_orchestrator(config_path: Optional[str] = None) -> Orchestrator:
    """Get an initialized orchestrator."""
    config = load_config(config_path)
    return Orchestrator(config)


@app.callback(invoke_without_command=True)
def main_callback(
    ctx: typer.Context,
    version: bool = typer.Option(False, "--version", "-v", help="Show version"),
):
    """CogAI - Cognitive AI System."""
    if version:
        console.print(f"[bold blue]CogAI[/bold blue] version {__version__}")
        raise typer.Exit()
    if ctx.invoked_subcommand is None:
        console.print(ctx.get_help())
        raise typer.Exit()


# Speech Commands

@speech_app.command("transcribe")
def speech_transcribe(
    file: Path = typer.Argument(..., help="Audio file to transcribe"),
    language: str = typer.Option("en", "--language", "-l", help="Language code"),
    model: str = typer.Option("default", "--model", "-m", help="Model to use"),
    config: Optional[str] = typer.Option(None, "--config", "-c", help="Config file"),
):
    """Transcribe audio file to text."""
    if not file.exists():
        console.print(f"[red]Error:[/red] File not found: {file}")
        raise typer.Exit(1)
    
    async def _transcribe():
        orchestrator = get_orchestrator(config)
        await orchestrator.initialize()
        
        try:
            with Progress(
                SpinnerColumn(),
                TextColumn("[progress.description]{task.description}"),
                console=console,
            ) as progress:
                progress.add_task("Transcribing...", total=None)
                
                result = await orchestrator.transcribe(
                    TranscriptionRequest(
                        audio_file_path=str(file),
                        language=language,
                        model=model,
                    )
                )
            
            console.print(Panel(result.text, title="Transcription", border_style="green"))
            console.print(f"[dim]Language: {result.language} | Confidence: {result.confidence:.2f}[/dim]")
            
        finally:
            await orchestrator.shutdown()
    
    asyncio.run(_transcribe())


@speech_app.command("say")
def speech_say(
    text: str = typer.Argument(..., help="Text to synthesize"),
    voice: str = typer.Option("alloy", "--voice", "-v", help="Voice to use"),
    output: Optional[Path] = typer.Option(None, "--output", "-o", help="Output file"),
    config: Optional[str] = typer.Option(None, "--config", "-c", help="Config file"),
):
    """Synthesize text to speech."""
    async def _synthesize():
        orchestrator = get_orchestrator(config)
        await orchestrator.initialize()
        
        try:
            with Progress(
                SpinnerColumn(),
                TextColumn("[progress.description]{task.description}"),
                console=console,
            ) as progress:
                progress.add_task("Synthesizing...", total=None)
                
                result = await orchestrator.synthesize(
                    SynthesisRequest(text=text, voice=voice)
                )
            
            if output:
                output.write_bytes(result.audio_data)
                console.print(f"[green]Audio saved to:[/green] {output}")
            else:
                console.print(f"[green]Synthesized {result.duration_seconds:.2f}s of audio[/green]")
            
        finally:
            await orchestrator.shutdown()
    
    asyncio.run(_synthesize())


# Attention Commands

@attention_app.command("status")
def attention_status(
    config: Optional[str] = typer.Option(None, "--config", "-c", help="Config file"),
):
    """Get current attention status."""
    async def _status():
        orchestrator = get_orchestrator(config)
        await orchestrator.initialize()
        
        try:
            result = await orchestrator.get_attention_state()
            
            table = Table(title="Attention Status")
            table.add_column("Property", style="cyan")
            table.add_column("Value", style="green")
            
            table.add_row("State", result.state.value)
            table.add_row("Confidence", f"{result.confidence:.2f}")
            if result.gaze_direction:
                table.add_row("Gaze Direction", f"({result.gaze_direction[0]:.2f}, {result.gaze_direction[1]:.2f})")
            if result.proximity_distance:
                table.add_row("Proximity", f"{result.proximity_distance:.2f}m")
            
            console.print(table)
            
        finally:
            await orchestrator.shutdown()
    
    asyncio.run(_status())


# Prediction Commands

@predict_app.command("apps")
def predict_apps(
    context: str = typer.Option("launcher", "--context", "-c", help="Context"),
    max_results: int = typer.Option(5, "--max", "-n", help="Max results"),
    config: Optional[str] = typer.Option(None, "--config", help="Config file"),
):
    """Get app predictions."""
    async def _predict():
        orchestrator = get_orchestrator(config)
        await orchestrator.initialize()
        
        try:
            result = await orchestrator.predict(
                PredictionRequest(context=context, max_results=max_results)
            )
            
            table = Table(title="App Predictions")
            table.add_column("Rank", style="dim")
            table.add_column("App", style="cyan")
            table.add_column("Package", style="dim")
            table.add_column("Score", style="green")
            
            for i, pred in enumerate(result.predictions, 1):
                table.add_row(
                    str(i),
                    pred.get("name", "Unknown"),
                    pred.get("package", ""),
                    f"{pred.get('score', 0):.2f}",
                )
            
            console.print(table)
            
        finally:
            await orchestrator.shutdown()
    
    asyncio.run(_predict())


# Chat Commands

@chat_app.command("send")
def chat_send(
    prompt: str = typer.Argument(..., help="Message to send"),
    model: str = typer.Option("default", "--model", "-m", help="Model to use"),
    provider: Optional[str] = typer.Option(None, "--provider", "-p", help="Provider"),
    system: Optional[str] = typer.Option(None, "--system", "-s", help="System prompt"),
    temperature: float = typer.Option(0.7, "--temperature", "-t", help="Temperature"),
    stream: bool = typer.Option(False, "--stream", help="Stream response"),
    config: Optional[str] = typer.Option(None, "--config", "-c", help="Config file"),
):
    """Send a chat message."""
    async def _chat():
        orchestrator = get_orchestrator(config)
        await orchestrator.initialize()
        
        try:
            messages = []
            if system:
                messages.append(ChatMessage(role="system", content=system))
            messages.append(ChatMessage(role="user", content=prompt))
            
            request = ChatRequest(
                messages=messages,
                model=model,
                provider=ProviderType(provider) if provider else None,
                temperature=temperature,
                stream=stream,
            )
            
            if stream:
                console.print("[bold]Assistant:[/bold] ", end="")
                async for chunk in orchestrator.chat_stream(request):
                    if "choices" in chunk and chunk["choices"]:
                        delta = chunk["choices"][0].get("delta", {})
                        content = delta.get("content", "")
                        console.print(content, end="")
                console.print()
            else:
                with Progress(
                    SpinnerColumn(),
                    TextColumn("[progress.description]{task.description}"),
                    console=console,
                ) as progress:
                    progress.add_task("Thinking...", total=None)
                    result = await orchestrator.chat(request)
                
                console.print(Panel(
                    result.message.content,
                    title=f"[bold]{result.model}[/bold]",
                    border_style="blue",
                ))
                
                if result.usage:
                    tokens = result.usage.get("prompt_tokens", 0) + result.usage.get("completion_tokens", 0)
                    console.print(f"[dim]Tokens: {tokens}[/dim]")
            
        finally:
            await orchestrator.shutdown()
    
    asyncio.run(_chat())


@chat_app.command("models")
def chat_models(
    provider: Optional[str] = typer.Option(None, "--provider", "-p", help="Filter by provider"),
    config: Optional[str] = typer.Option(None, "--config", "-c", help="Config file"),
):
    """List available models."""
    orchestrator = get_orchestrator(config)
    
    models = orchestrator.list_models(
        ProviderType(provider) if provider else None
    )
    
    table = Table(title="Available Models")
    table.add_column("Model ID", style="cyan")
    table.add_column("Provider", style="green")
    table.add_column("Context", style="dim")
    table.add_column("Price (in/out)", style="yellow")
    
    for model in models:
        table.add_row(
            model["id"],
            model["provider"],
            str(model["context_length"]),
            f"${model['price_input']:.2f}/${model['price_output']:.2f}",
        )
    
    console.print(table)


# Config Commands

@config_app.command("show")
def config_show(
    config: Optional[str] = typer.Option(None, "--config", "-c", help="Config file"),
):
    """Show current configuration."""
    cfg = load_config(config)
    console.print_json(json.dumps(cfg.model_dump(), indent=2, default=str))


@config_app.command("init")
def config_init(
    output: Path = typer.Option(
        Path.home() / ".cogai" / "config.json",
        "--output", "-o",
        help="Output path",
    ),
):
    """Initialize a new configuration file."""
    from cogai.core.config import save_config
    
    config = Config.default()
    save_config(config, str(output))
    console.print(f"[green]Configuration saved to:[/green] {output}")


# Main entry point
if __name__ == "__main__":
    app()
