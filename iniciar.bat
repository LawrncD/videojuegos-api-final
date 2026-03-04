@echo off
echo ========================================
echo    VIDEOJUEGOS API - Spring Boot
echo ========================================
echo.
echo Iniciando la aplicacion...
echo La API estara disponible en: http://localhost:8080
echo.
echo Endpoints principales:
echo   - Desarrolladoras: http://localhost:8080/api/desarrolladoras
echo   - Videojuegos:     http://localhost:8080/api/videojuegos
echo   - Consola H2:      http://localhost:8080/h2-console
echo.
echo Presiona Ctrl+C para detener el servidor.
echo ========================================
echo.
cd /d "%~dp0"
mvn spring-boot:run
pause
