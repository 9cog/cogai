# Integration Architecture: Cognitive AI System

## 1. Introduction

This document outlines the proposed software architecture for integrating the capabilities of the Google Android System Intelligence (AS) and CrossTalk APKs into a unified Cognitive AI System. The design leverages existing components from the `coggml` and `coglow` repositories to create a modular, scalable, and highly performant platform.

## 2. Core Principles

The architecture is guided by the following principles:

- **Modularity**: Each component is designed as a self-contained service with a well-defined API, promoting separation of concerns and independent development.
- **Extensibility**: The system is designed to easily accommodate new AI models, providers, and services with minimal code changes.
- **Performance**: The architecture prioritizes low-latency inference by leveraging on-device processing (Google AS, `coggml`) and efficient cloud providers (CrossTalk).
- **Testability**: A comprehensive testing strategy is integrated into the design, with a focus on unit, integration, and end-to-end (E2E) testing.

## 3. High-Level Architecture

The system is composed of four primary layers:

1.  **Interface Layer**: Exposes the system's capabilities through a unified API and a command-line interface (CLI).
2.  **Orchestration Layer**: The core of the system, responsible for routing requests, managing workflows, and coordinating the various services.
3.  **Service Abstraction Layer**: Provides a consistent interface to the underlying AI services, abstracting away the complexities of each implementation.
4.  **Backend Service Layer**: Contains the actual AI service implementations, including local on-device models and external cloud-based providers.

```mermaid
graph TD
    subgraph Interface Layer
        A[Unified API]
        B[CLI]
    end

    subgraph Orchestration Layer
        C{Core Orchestrator}
    end

    subgraph Service Abstraction Layer
        D[Speech Service]
        E[Attention Service]
        F[Prediction Service]
        G[LLM Gateway]
    end

    subgraph Backend Service Layer
        H[Google AS SODA]
        I[Google AS Attention]
        J[Google AS Prediction]
        K[CrossTalk Providers]
        L[coggml/coglow Engine]
    end

    A --> C
    B --> C

    C --> D
    C --> E
    C --> F
    C --> G

    D --> H
    D --> L
    E --> I
    F --> J
    G --> K
```

## 4. Component Breakdown

### 4.1. Core Orchestrator

The **Core Orchestrator** is the central hub of the system. It receives requests from the API and CLI, determines the appropriate workflow, and invokes the necessary services through the abstraction layer. It will manage the flow of data between services, such as piping the output of the Speech Service to the LLM Gateway.

### 4.2. Service Abstraction Layer

-   **Speech Service**: Provides a unified interface for speech-to-text and text-to-speech. It will intelligently route requests to either the on-device Google AS SODA engine for low-latency transcription or the CrossTalk TTS providers for high-quality voice synthesis.

-   **Attention Service**: Exposes the attention detection capabilities of Google AS, providing information about user presence, gaze, and proximity. This can be used to create more intuitive and responsive user experiences.

-   **Prediction Service**: Abstracts the app and content prediction features of Google AS, allowing the system to suggest relevant actions and information to the user.

-   **LLM Gateway**: Manages the various LLM providers available through CrossTalk. It will handle provider selection, request formatting, and response normalization, presenting a single, consistent interface to the Core Orchestrator.

### 4.3. Backend Service Layer

-   **Google AS Services**: These components will be implemented as wrappers around the functionalities extracted from the Google AS APK. They will run as background services on the target device.

-   **CrossTalk Providers**: The LLM and TTS providers from the CrossTalk `models.json` will be integrated into the LLM Gateway. The system will be able to dynamically load and query these providers based on user configuration.

-   **`coggml`/`coglow` Engine**: The `coggml` library will be used to run the extracted TFLite models locally for tasks like language identification, text detection, and other custom ML workflows. `coglow`'s infrastructure will be adapted for model compilation and optimization.

## 5. API and CLI Design

### 5.1. Unified API

The API will be designed using a RESTful architecture, with endpoints for each of the core services:

-   `POST /v1/speech:transcribe`: Transcribe audio to text.
-   `POST /v1/speech:synthesize`: Synthesize text to audio.
-   `GET /v1/attention`: Get the current user attention state.
-   `POST /v1/predict`: Get app or content predictions.
-   `POST /v1/chat/completions`: Interact with the LLM Gateway.

### 5.2. Command-Line Interface (CLI)

A powerful CLI will be developed for developers and power users:

-   `cogai speech transcribe <file>`: Transcribe an audio file.
-   `cogai speech say <text>`: Synthesize text and play it back.
-   `cogai attention status`: Get the current attention status.
-   `cogai predict apps`: Get app predictions.
-   `cogai chat "<prompt>"`: Start a chat session with an LLM.

## 6. Testing and Deployment

-   **Testing**: The testing strategy will be based on the practices observed in the `coglow` repository. This includes:
    -   **Unit Tests**: Using `pytest` to test individual components in isolation.
    -   **Integration Tests**: Verifying the interaction between different services.
    -   **E2E Tests**: Simulating real-world user scenarios.
-   **CI/CD**: A CI/CD pipeline will be set up using GitHub Actions to automate the testing and build process.
-   **Release Builds**: The system will be packaged into distributable binaries for target platforms, with separate builds for the core engine, API server, and CLI.
