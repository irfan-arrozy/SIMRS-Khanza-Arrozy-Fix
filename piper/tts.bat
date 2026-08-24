@echo off

cd /d "%~dp0"

piper.exe ^
-m id_ID-news_tts-medium.onnx ^
 -f output.wav ^
 < text.txt

powershell -Command ^
"$p = New-Object Media.SoundPlayer 'output.wav'; $p.Load(); $p.PlaySync();"

exit /b