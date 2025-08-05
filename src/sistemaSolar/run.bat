@echo off
javac -cp ".;C:\mysql-connector-j-9.2.0.jar" sistemaSolar\*.java
java -cp ".;C:\mysql-connector-j-9.2.0.jar" sistemaSolar.Main
pause

