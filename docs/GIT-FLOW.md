# Git Flow utilizado en el proyecto

Git Flow es una convención de ramas que se aplica utilizando Git; no sustituye a Git ni a GitHub Actions.

- `main`: versiones estables y entregables.
- `develop`: integración de cambios para la siguiente versión.
- `feature/<nombre>`: desarrollo de funcionalidades desde `develop`.
- `release/<version>`: preparación de una versión candidata.
- `hotfix/<nombre>`: correcciones urgentes desde `main`.

## Flujo sugerido

1. Crear `develop` a partir de `main`.
2. Crear una rama `feature/...` desde `develop`.
3. Realizar commits pequeños y descriptivos.
4. Abrir un Pull Request hacia `develop`.
5. Revisar que GitHub Actions ejecute compilación, pruebas y análisis de dependencias.
6. Integrar el cambio únicamente después de revisar los resultados.
7. Preparar una rama `release/...` y finalmente integrar la versión estable en `main`.

Para este ejercicio se documenta el flujo; las ramas deberán crearse en el repositorio GitHub durante la prueba práctica.
