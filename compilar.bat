@echo off
if exist out rmdir /s /q out
dir /s /b src\main\java\*.java > fuentes.txt
javac -cp lib\gson-2.11.0.jar -d out @fuentes.txt