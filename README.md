Módulo de clientes: back-end con Spring Boot (AA3-EV01) y front-end con React (AA4-EV03)
**Aprendiz:** Maryury Cárdenas Ortega  
**Ficha:** 3336248  
**Programa:** Análisis y desarrollo de software (SENA)  
**Correo:** maryurycardenas733@gmail.com  
**Repositorio:** https://github.com/maryurycardenas/modulo-clientes.git

## Cumplimiento de la lista de chequeo
| Indicador | Dónde se evidencia |
|---|---|
| Selecciona y aplica un framework | **Spring Boot 3** (Spring MVC + Thymeleaf + Spring Data JPA), ver `pom.xml` y el paquete `com.sena.clientes` |
| Integra herramientas para almacenamiento de datos | **Spring Data JPA + Hibernate** con base de datos **H2** en archivo (`application.properties`, entidad `Cliente`, `ClienteRepository`) |
| Estándar de codificación definido y comentarios | `ESTANDAR_CODIFICACION.md`; comentarios Javadoc y de línea en todas las clases |
| Estándar de codificación definido | Arquitectura por capas (model, repository, service, controller) y convenciones de nombres |
| Versionamiento (requisito de la guía) | Git: historial de commits y `ENLACE_REPOSITORIO.txt` |

## Arquitectura
`Navegador -> ClienteController -> ClienteService -> ClienteRepository -> Base de datos H2`

## Ejecutar
Requisitos: Java 17 o superior y Maven.
1. `mvn spring-boot:run`
2. Abrir `http://localhost:8080/clientes`
3. (Opcional) ver los datos en `http://localhost:8080/h2-console` con JDBC URL `jdbc:h2:file:./data/clientesdb`, usuario `sa`, sin contraseña.

## Pruebas
- Automáticas: `mvn test` (pruebas del repositorio con `@DataJpaTest`).
- Manuales: listar, buscar "ana", crear un cliente válido, crear uno con correo inválido (muestra error), editar, eliminar.
