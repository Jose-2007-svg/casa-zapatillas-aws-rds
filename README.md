# La Casa de las Zapatillas — Spring Boot + AWS RDS

Sistema web de gestión de inventario y ventas desarrollado para **La Casa de las Zapatillas E.I.R.L.** con arquitectura en capas, interfaz web Thymeleaf, API REST y base de datos MySQL alojada en **AWS RDS**.

## Tecnologías utilizadas

- **Backend:** Java 25, Spring Boot 4.2.0, Spring Data JPA, Spring Web MVC, Lombok
- **Frontend:** Thymeleaf, Bootstrap 5.3.8
- **Base de datos:** MySQL 8 (`bdcasazapatillas20262`) en AWS RDS
- **Herramientas:** Maven Wrapper (`mvnw`), Postman

## Estructura del proyecto

- `src/main/java/pe/com/casazapatillas/`:
  - `config/` — Configuración web (`WebConfig`)
  - `controller/` — Controladores MVC (vistas Thymeleaf)
  - `restcontroller/` — Endpoints REST (`/api/*`)
  - `entity/` — Entidades JPA
  - `repository/` — Repositorios Spring Data
  - `service/` e `impl/` — Lógica de negocio
- `src/main/resources/templates/` — 46 vistas HTML (`index`, `menuprincipal` y 4 vistas por módulo)
- `database/` — Scripts SQL de creación y carga de datos
- `docs/` — Diagramas lógico/físico y colección de Postman

## Módulos incluidos (Web + API REST)

Todos los módulos incluyen CRUD completo y borrado lógico (`habilitar` / `deshabilitar`):

- **Mantenimiento simple:** Distrito, Sexo, Tipo de Documento, Estado Civil, Rol, Marca, Categoría, Color
- **Mantenimiento cruzado:** Cliente, Empleado, Producto (Zapatillas)

> La pantalla de inicio (`index.html`) presenta el formulario visual de ingreso con acceso directo al menú principal (`/menuprincipal`).

## Configuración y ejecución local

1. Copia `src/main/resources/application.properties.example` como `src/main/resources/application.properties`.
2. Completa tu URL JDBC, usuario y contraseña de MySQL o AWS RDS.
3. Ejecuta los scripts de la carpeta `database/` en tu base de datos `bdcasazapatillas20262`.
4. Inicia la aplicación desde tu IDE o con Maven:

   ./mvnw spring-boot:run

5. Abre en tu navegador: `http://localhost:5000/casazapatillas`

## Vista previa

<img src="docs/Login.jpeg" alt="Pantalla de ingreso - La Casa de las Zapatillas" width="100%">

## Diagramas de base de datos

### Modelo Lógico
<img src="docs/Modelo%20L%C3%B3gicol.png" alt="Modelo Lógico" width="100%">

### Modelo Físico
<img src="docs/Modelo%20F%C3%ADsico.png" alt="Modelo Físico" width="100%">

## Autor

José Yone Ramírez Campos — Proyecto de Evaluación Integral (ISIL)