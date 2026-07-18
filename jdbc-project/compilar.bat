@echo off
echo === COMPILANDO PROYECTO JDBC ===
javac -cp "lib\postgresql-42.7.7.jar" -d out src\com\taller\*.java
if %errorlevel% neq 0 (
    echo ERROR EN COMPILACION
    pause
    exit /b 1
)

echo === EJECUTANDO CRUD (ProductoDAO) ===
java -cp "out;lib\postgresql-42.7.7.jar" com.taller.ProductoDAO

echo.
echo === EJECUTANDO SQL INJECTION DEMO ===
java -cp "out;lib\postgresql-42.7.7.jar" com.taller.SqlInjectionDemo

pause
