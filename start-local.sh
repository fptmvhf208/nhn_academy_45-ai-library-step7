#!/bin/zsh
set -e
DIR="$(cd "$(dirname "$0")" && pwd)"

echo "=== 1) Ollama 서비스 확인 ==="
if ! curl -sf http://localhost:11434/api/tags >/dev/null 2>&1; then
  echo "Ollama 시작 중..."
  brew services start ollama
  sleep 3
fi

echo "=== 2) 모델 확인 ==="
if ! ollama list | grep -q "qwen2.5:1.5b-local"; then
  echo "모델 없음 → setup-local-ollama.sh 실행"
  "$DIR/setup-local-ollama.sh"
fi

echo "=== 3) 기존 서버 종료 ==="
"$DIR/stop.sh"

echo "=== 4) Spring Boot 시작 (local 프로필, port 8088) ==="
echo "    접속: http://localhost:8088/ai-assistant"
cd "$DIR"
mvn spring-boot:run -Dspring-boot.run.profiles=local