# CogAI Makefile
# Build automation for development, testing, and release

.PHONY: help install install-dev lint format test test-unit test-integration test-e2e test-all coverage build clean docker docker-build docker-push release docs

PYTHON := python3
PIP := pip3
PYTEST := pytest
DOCKER := docker
VERSION := $(shell $(PYTHON) -c "from cogai import __version__; print(__version__)")

# Default target
help:
	@echo "CogAI Build System"
	@echo ""
	@echo "Usage: make [target]"
	@echo ""
	@echo "Development:"
	@echo "  install       Install package in production mode"
	@echo "  install-dev   Install package in development mode with all dependencies"
	@echo "  lint          Run linters (ruff, black, mypy)"
	@echo "  format        Format code with black and ruff"
	@echo ""
	@echo "Testing:"
	@echo "  test          Run all tests"
	@echo "  test-unit     Run unit tests only"
	@echo "  test-integration  Run integration tests only"
	@echo "  test-e2e      Run end-to-end tests only"
	@echo "  coverage      Run tests with coverage report"
	@echo ""
	@echo "Building:"
	@echo "  build         Build Python package"
	@echo "  build-binary  Build standalone binary with PyInstaller"
	@echo "  docker        Build Docker image"
	@echo "  clean         Clean build artifacts"
	@echo ""
	@echo "Release:"
	@echo "  release       Create a new release"
	@echo "  publish       Publish to PyPI"
	@echo ""
	@echo "Documentation:"
	@echo "  docs          Build documentation"
	@echo ""
	@echo "Current version: $(VERSION)"

# Development targets
install:
	$(PIP) install -e .

install-dev:
	$(PIP) install -e ".[all]"
	pre-commit install || true

lint:
	ruff check src/ tests/
	black --check src/ tests/
	mypy src/cogai --ignore-missing-imports

format:
	ruff check --fix src/ tests/
	black src/ tests/

# Testing targets
test: test-unit test-integration

test-unit:
	$(PYTEST) tests/unit -v -m "unit"

test-integration:
	$(PYTEST) tests/integration -v -m "integration"

test-e2e:
	$(PYTEST) tests/e2e -v -m "e2e and not requires_api_key"

test-all:
	$(PYTEST) tests/ -v

coverage:
	$(PYTEST) tests/ -v --cov=cogai --cov-report=html --cov-report=term-missing
	@echo "Coverage report generated in htmlcov/"

# Build targets
build:
	$(PYTHON) -m build
	@echo "Package built in dist/"

build-binary:
	$(PIP) install pyinstaller
	pyinstaller --onefile --name cogai src/cogai/cli/main.py
	@echo "Binary built in dist/cogai"

docker:
	$(DOCKER) build -t cogai:$(VERSION) -t cogai:latest .

docker-build: docker

docker-push:
	$(DOCKER) push cogai:$(VERSION)
	$(DOCKER) push cogai:latest

# Clean targets
clean:
	rm -rf build/
	rm -rf dist/
	rm -rf *.egg-info/
	rm -rf src/*.egg-info/
	rm -rf .pytest_cache/
	rm -rf .mypy_cache/
	rm -rf .ruff_cache/
	rm -rf htmlcov/
	rm -rf .coverage
	rm -rf coverage.xml
	find . -type d -name __pycache__ -exec rm -rf {} + 2>/dev/null || true
	find . -type f -name "*.pyc" -delete

# Release targets
release:
	@echo "Creating release v$(VERSION)"
	git tag -a v$(VERSION) -m "Release v$(VERSION)"
	git push origin v$(VERSION)

publish:
	$(PYTHON) -m build
	twine check dist/*
	twine upload dist/*

# Documentation targets
docs:
	@echo "Building documentation..."
	cd docs && make html
	@echo "Documentation built in docs/_build/html/"

# Development server
serve:
	$(PYTHON) -m uvicorn cogai.api.server:app --reload --host 0.0.0.0 --port 8080

# Run CLI
cli:
	$(PYTHON) -m cogai.cli.main $(ARGS)
