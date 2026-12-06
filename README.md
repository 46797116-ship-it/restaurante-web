# Restaurante Sabor Continental — Sistema Web de Pedidos y Cocina

Aplicación web desarrollada en **Java 17** con **Spring Boot 3**, **Thymeleaf**, **HTML5** y **CSS3** para la Evaluación Final de la asignatura **Construcción de Software** (Universidad Continental).

Permite gestionar en memoria (sin base de datos externa) dos procesos esenciales de un restaurante:
1. **Registro de pedidos por mesa**: selección o ingreso de plato, cantidad, precio unitario, validación de datos y cálculo automático del importe total en soles (`S/`).
2. **Gestión de cocina**: consulta de la cola de platos en estado `PENDIENTE` y cambio de estado a `LISTO` cuando finaliza su preparación.

---

## Tecnologías utilizadas

- **Lenguaje**: Java 17 (compatible con ejecución sobre JDK 17 o JDK 21 LTS mediante `--release 17`)
- **Framework Web**: Spring Boot 3.4.5 (`spring-boot-starter-web`, `spring-boot-starter-validation`)
- **Motor de plantillas**: Thymeleaf (`spring-boot-starter-thymeleaf`) + HTML5 semántico + CSS3 responsivo
- **Construcción**: Apache Maven 3.9 (incluye Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Pruebas automatizadas**: JUnit 5 + Spring MockMvc (`spring-boot-starter-test`)
- **Control de versiones**: Git (`main` y `develop`) + GitHub

---

## Estructura del proyecto

```text
restaurante-web/
├── .mvn/wrapper/                  # Configuración de Maven Wrapper
├── docs/
│   └── INFORME_TECNICO.md         # Informe técnico de referencia
├── src/
│   ├── main/
│   │   ├── java/restaurante/
│   │   │   ├── app/
│   │   │   │   └── RestauranteWebApplication.java
│   │   │   ├── controlador/
│   │   │   │   ├── PedidoController.java
│   │   │   │   └── CocinaController.java
│   │   │   ├── modelo/
│   │   │   │   ├── EstadoPedido.java
│   │   │   │   ├── Pedido.java
│   │   │   │   ├── PedidoForm.java
│   │   │   │   └── PlatoCarta.java
│   │   │   ├── repositorio/
│   │   │   │   ├── PedidoRepository.java
│   │   │   │   └── EnMemoriaPedidoRepository.java
│   │   │   └── servicio/
│   │   │       └── PedidoService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/css/estilos.css
│   │       └── templates/
│   │           ├── pedidos.html
│   │           └── cocina.html
│   └── test/
│       └── java/restaurante/
│           ├── controlador/RestauranteControladoresTest.java
│           └── servicio/PedidoServiceTest.java
├── .dockerignore
├── .gitignore
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
└── README_ENTREGA.md
```

---

## Ejecución local

### Requisitos previos
- **JDK 17** o superior instalado (`java -version`).
- Utilizar directamente el **Maven Wrapper** incluido (`.\mvnw.cmd` en Windows / `./mvnw` en Linux y macOS), sin necesidad de instalar Maven por separado.

### Iniciar la aplicación en Windows (PowerShell o desde un IDE)

- **Desde PowerShell con Maven Wrapper**:
```powershell
cd D:\ProyectoRestaurante\restaurante-web
.\mvnw.cmd spring-boot:run
```

- **Desde cualquier IDE Java**: ejecutar el método `main` de la clase principal `restaurante.app.RestauranteWebApplication` (`src/main/java/restaurante/app/RestauranteWebApplication.java`).

> **Nota sobre el puerto**: Por defecto la aplicación inicia en `http://localhost:8080`. Si el puerto `8080` está ocupado en el equipo, se puede definir otro puerto libre con la variable `PORT`:
> ```powershell
> $env:PORT=8085; .\mvnw.cmd spring-boot:run
> ```

Rutas principales en el navegador:
- **Registro de pedidos**: `http://localhost:8080/pedidos` (o `/`)
- **Gestión de cocina**: `http://localhost:8080/cocina`

---

## Ejecución de pruebas unitarias (JUnit 5)

Para ejecutar las 10 pruebas automatizadas del proyecto:

```powershell
cd D:\ProyectoRestaurante\restaurante-web
.\mvnw.cmd clean test
```

Pruebas incluidas:
- `PedidoServiceTest` (7 pruebas unitarias): cálculo de importe total, estado inicial `PENDIENTE`, validaciones de mesa, plato, cantidad y precio, filtrado de pendientes, cambio a `LISTO`, manejo de ID inexistente y suma general de importes.
- `RestauranteControladoresTest` (3 pruebas MVC): carga de vista `/pedidos`, flujo completo HTTP `POST /pedidos` → `GET /cocina` → `POST /cocina/{id}/listo`, y validación de errores del formulario.
