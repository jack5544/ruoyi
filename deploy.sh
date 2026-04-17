echo "=============================="
echo "  Restart Backend"
echo "=============================="

BACKEND_DIR=/root/tsyfinance/Ruoyi/ruoyi-admin

cd $BACKEND_DIR || exit

echo "Finding jar..."
JAR_PATH=$(ls -t target/*.jar | head -n 1)

if [ -z "$JAR_PATH" ]; then
  echo "Jar not found!"
  exit 1
fi

echo "Using: $JAR_PATH"

echo "Stopping old process..."
pkill -f ruoyi-admin.jar
sleep 2

echo "Starting..."
nohup java -Xms256m -Xmx512m -jar "$JAR_PATH" > app.log 2>&1 &
sleep 3

PID=$(ps -ef | grep ruoyi-admin.jar | grep -v grep | awk '{print $2}')
if [ -n "$PID" ]; then
  echo "Started, PID: $PID"
else
  echo "Failed! Check: tail -f $BACKEND_DIR/app.log"
fi

echo "=============================="