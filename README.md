# Restaurante Sabor Continental — Sistema Web de Pedidos y Cocina

Aplicación web desarrollada en **Java 17** con **Spring Boot 3**, **Thymeleaf**, **HTML5** y **CSS3** para la Evaluación Final de la asignatura **Construcción de Software** (Universidad Continental).

Permite gestionar de forma ágil y en memoria (sin base de datos externa) dos procesos esenciales de un restaurante:
1. **Registro de pedidos por mesa**: selección o ingreso de plato, cantidad, precio unitario, validación de datos y cálculo automático del importe total en soles (`S/`).
2. **Gestión de cocina**: consulta de la cola de platos en estado `PENDIENTE` y cambio de estado a `LISTO` cuando finaliza su preparación.

---

## Tecnologías utilizadas

- **Lenguaje**: Java 17 (compatible con ejecución sobre JDK 17 o JDK 21 LTS mediante `--release 17`)
- **Framework Web**: Spring Boot 3.4.5 (`spring-boot-starter-web`, `spring-boot-starter-validation`)
- **Motor de plantillas**: Thymeleaf (`spring-boot-starter-thymeleaf`) + HTML5 semántico + CSS3 responsivo
- **Construcción**: Apache Maven 3.9 (incluye Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Pruebas automatizadas**: JUnit 5 + Spring MockMvc (`spring-boot-starter-test`)
- **Contenedores**: Docker Desktop (construcción multi-etapa con `maven:3.9.9-eclipse-temurin-17` y `eclipse-temurin:17-jre-jammy`)
- **Control de versiones**: Git (`main` y `develop`) + GitHub

---

## Estructura del proyecto

```text
restaurante-web/
├── .mvn/wrapper/                  # Configuración de Maven Wrapper
├── docs/
│   ├── INFORME_TECNICO.md         # Informe técnico de la Evaluación Final
│   └── EVIDENCIAS_PENDIENTES.md   # Lista de capturas requeridas para la entrega
├── src/
│   ├── main/
│   │   ├── java/pe/edu/continental/restaurante/
│   │   │   ├── RestauranteWebApplication.java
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
│       └── java/pe/edu/continental/restaurante/
│           ├── controlador/RestauranteControladoresTest.java
│           └── servicio/PedidoServiceTest.java
├── .dockerignore
├── .gitignore
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## Ejecución local

### Requisitos previos
- **JDK 17** o superior instalado (`java -version`).
- **Maven 3.9+** o utilizar directamente el **Maven Wrapper** incluido (`.\mvnw.cmd` en Windows / `./mvnw` en Linux y macOS).

### Iniciar la aplicación en Windows (PowerShell)

```powershell
cd D:\ProyectoRestaurante\restaurante-web
.\mvnw.cmd spring-boot:run
```

> **Nota sobre el puerto**: Por defecto la aplicación inicia en `http://localhost:8080`. Si el puerto `8080` está ocupado por otro servicio en tu equipo, puedes definir otro puerto mediante la variable `PORT`:
> ```powershell
> $env:PORT=8086; .\mvnw.cmd spring-boot:run
> ```

Rutas principales en el navegador:
- **Registro de pedidos**: `http://localhost:8080/pedidos` (o `/`)
- **Gestión de cocina**: `http://localhost:8080/cocina`

---

## Ejecución de pruebas unitarias (JUnit 5)

Para ejecutar toda la batería de pruebas unitarias y de controladores:

```powershell
cd D:\ProyectoRestaurante\restaurante-web
.\mvnw.cmd test
```

Si cuentas con Maven instalado localmente (por ejemplo en `C:\apache-maven-3.9.15-bin\apache-maven-3.9.15\bin\mvn.cmd`):

```powershell
& "C:\apache-maven-3.9.15-bin\apache-maven-3.9.15\bin\mvn.cmd" test
```

Pruebas incluidas (10 pruebas en total):
- `PedidoServiceTest` (7 pruebas unitarias): cálculo de importe total, estado inicial `PENDIENTE`, validaciones de mesa, plato, cantidad y precio, filtrado de pendientes, cambio a `LISTO`, manejo de ID inexistente y suma general de ventas.
- `RestauranteControladoresTest` (3 pruebas MVC): carga de vista `/pedidos`, flujo completo HTTP `POST /pedidos` → `GET /cocina` → `POST /cocina/{id}/listo`, y validación de errores del formulario.

---

## Construcción y ejecución con Docker

### 1. Construir la imagen local

```powershell
cd D:\ProyectoRestaurante\restaurante-web
docker build -t restaurante-web:1.0.0 .
```

### 2. Ejecutar el contenedor publicando el puerto 8080

Si el puerto `8080` del equipo anfitrión está libre:

```powershell
docker run -d --name restaurante-web -p 8080:8080 restaurante-web:1.0.0
```

Acceso en navegador: `http://localhost:8080/pedidos`

Si el puerto `8080` del host ya está ocupado por otro contenedor local, publica hacia otro puerto libre del host (por ejemplo `8085:8080`):

```powershell
docker run -d --name restaurante-web -p 8085:8080 restaurante-web:1.0.0
```

Acceso en navegador: `http://localhost:8085/pedidos`

### 3. Consultar logs y detener el contenedor

```powershell
docker logs restaurante-web
docker stop restaurante-web
docker rm restaurante-web
```
