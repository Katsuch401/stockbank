#!/usr/bin/env bash
set -euo pipefail

PORT="${1:-8081}"
IMAGE_NAME="spring-boot-app"

echo "Building Docker image..."
docker build -t "$IMAGE_NAME" .

echo "Starting application on http://localhost:$PORT"
docker run --rm \
  -e SERVER_PORT="$PORT" \
  -p "$PORT:$PORT" \
  "$IMAGE_NAME"