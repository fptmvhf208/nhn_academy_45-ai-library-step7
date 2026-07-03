#!/bin/zsh
echo "=== ai-library-step7 서버 종료 (8087, 8088) ==="
for PORT in 8087 8088; do
  PIDS=$(lsof -ti :$PORT 2>/dev/null)
  if [ -n "$PIDS" ]; then
    kill -9 $PIDS
    echo "종료됨: port $PORT → PID $PIDS"
  fi
done
echo "완료"