@echo off
echo ========================================
echo Servicio REST de Empleados - PruebaParameta
echo ========================================
echo.

echo Compilando el proyecto...
mvn clean compile

if %ERRORLEVEL% NEQ 0 (
    echo Error durante la compilacion. Verificar que Maven esté instalado.
    pause
    exit /b 1
)

echo.
echo Ejecutando el servicio...
mvn spring-boot:run

echo.
echo Servicio finalizado.
pause