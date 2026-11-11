# Evidencias de evaluación

Guardar aquí únicamente capturas reales tomadas durante la ejecución local o desde GitHub Actions. No agregar capturas de ejemplo ni credenciales, tokens o datos personales.

## Capturas pendientes

- [ ] `01-github-actions-build.png` — ejecución exitosa del workflow y job Build and automated tests.
- [ ] `02-maven-tests.png` — salida local de `mvn clean test` o resumen de pruebas de GitHub Actions.
- [ ] `03-owasp-report.png` — reporte HTML de OWASP Dependency-Check abierto en el navegador.
- [ ] `04-git-flow-branches.png` — ramas `main`, `develop` y una rama `feature/*` visibles en GitHub.

## Cómo obtenerlas

1. Subir el proyecto a GitHub y abrir la pestaña **Actions**.
2. Abrir una ejecución del workflow y capturar los jobs completados.
3. Descargar el artefacto `maven-test-reports` para consultar los resultados de pruebas.
4. Descargar `owasp-dependency-check-report` y abrir el HTML para capturar el resumen del análisis.
5. Abrir **Branches** en GitHub y capturar las ramas utilizadas.

Los artefactos de GitHub Actions se conservan durante 14 días en esta configuración. Descargar y guardar los reportes importantes en esta carpeta antes de que expire ese periodo.
