#!/bin/zsh
set -e

MODEL_DIR="$HOME/.ollama/models/import"
GGUF="qwen2.5-1.5b-instruct-q4_k_m.gguf"
HF_URL="https://huggingface.co/Qwen/Qwen2.5-1.5B-Instruct-GGUF/resolve/main/${GGUF}"
MODEL_NAME="qwen2.5:1.5b-local"

echo "=== Ollama 로컬 모델 설치 (HuggingFace 경유) ==="
echo "※ ollama pull 이 R2 타임아웃 나는 경우 이 스크립트를 사용하세요."
echo ""

# 1) Ollama 서비스
if ! curl -sf http://localhost:11434/api/tags >/dev/null 2>&1; then
  echo "[1/4] Ollama 서비스 시작..."
  brew services start ollama
  sleep 3
else
  echo "[1/4] Ollama 서비스 실행 중 ✅"
fi

# 2) 이미 등록된 모델 확인
if ollama list | grep -q "${MODEL_NAME}"; then
  echo "[2/4] 모델 '${MODEL_NAME}' 이미 있음 ✅"
else
  mkdir -p "$MODEL_DIR"

  if [ ! -f "$MODEL_DIR/$GGUF" ]; then
    echo "[2/4] HuggingFace에서 GGUF 다운로드 (~1GB, 5~15분)..."
    echo "      URL: $HF_URL"
    curl -L --progress-bar -o "$MODEL_DIR/$GGUF" "$HF_URL"
    echo ""
    echo "      다운로드 완료 ✅"
  else
    echo "[2/4] GGUF 파일 이미 있음 ✅ ($MODEL_DIR/$GGUF)"
  fi

  echo "[3/4] Ollama에 모델 등록..."
  cat > "$MODEL_DIR/Modelfile" <<EOF
FROM $MODEL_DIR/$GGUF
PARAMETER temperature 0.3
EOF
  ollama create "$MODEL_NAME" -f "$MODEL_DIR/Modelfile"
  echo "      모델 등록 완료 ✅"
fi

echo "[4/4] 확인"
ollama list | grep qwen2.5 || ollama list

echo ""
echo "=== 완료 ==="
echo "프로젝트 실행:"
echo "  cd $(cd "$(dirname "$0")" && pwd)"
echo "  mvn spring-boot:run -Dspring-boot.run.profiles=local"
echo ""
echo "또는: ./start-local.sh"