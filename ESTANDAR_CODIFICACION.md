# Estándar de codificación aplicado

Basado en las convenciones de Java (Oracle Code Conventions) y en el estilo habitual de Spring.

1. **Nombres de clases:** `PascalCase` (`ClienteController`). Métodos y variables: `camelCase` (`buscarPorId`). Constantes: `MAYUSCULAS_CON_GUION_BAJO` (`VISTA_LISTA`).
2. **Paquetes en minúscula**, organizados por capas: `model`, `repository`, `service`, `controller`.
3. **Una clase por archivo**, con el mismo nombre del archivo.
4. **Indentación de 4 espacios**, llaves en la misma línea de la declaración y líneas de máximo ~100 caracteres.
5. **Comentarios Javadoc (`/** ... */`)** en cada clase y en los métodos principales; comentarios de línea (`//`) para explicar decisiones puntuales.
6. **Arquitectura por capas:** el controlador no accede directo a la base de datos; usa el servicio, y el servicio usa el repositorio.
7. **Validación** con anotaciones (`@NotBlank`, `@Email`, `@Pattern`) en la entidad.
8. **GET para consultar y POST para modificar datos.**
9. **Mensajes al usuario en español** y sin datos sensibles en el código.
