# Informe Técnico — Evaluación Final de Construcción de Software

---

## 1. Portada y datos del proyecto

| Campo | Detalle |
| :--- | :--- |
| **Universidad** | Universidad Continental |
| **Facultad / Escuela** | Ingeniería de Sistemas e Informática *(verificar denominación exacta)* |
| **Asignatura** | Construcción de Software — Evaluación Final |
| **Título del proyecto** | Sistema Web de Registro de Pedidos y Gestión de Cocina (`restaurante-web`) |
| **Estudiante** | `[POR COMPLETAR: Apellidos y Nombres]` |
| **Código / Correo institucional** | `46797116@continental.edu.pe` |
| **Docente** | `[POR COMPLETAR: Nombre del docente]` |
| **NRC / Sección** | `[POR COMPLETAR]` |
| **Repositorio remoto** | https://github.com/46797116-ship-it/restaurante-web |
| **Fecha de entrega** | Diciembre de 2026 |

---

## 2. Resumen ejecutivo

El presente proyecto implementa una aplicación web ligera y funcional orientada a la operación diaria de un restaurante, enfocada en resolver la comunicación entre el salón (toma de comandas por mesa) y el área de cocina (preparación y despacho de platos). El sistema permite registrar pedidos indicando número de mesa, plato, cantidad y precio unitario, aplicando validaciones en servidor y calculando automáticamente el importe total de cada pedido y el acumulado general. Asimismo, ofrece un panel de cocina donde se visualizan los platos pendientes de preparación (`PENDIENTE`) y se actualiza su estado a `LISTO`.

La solución fue construida con **Java 17**, **Spring Boot 3.4.5**, **Maven**, **Thymeleaf**, **HTML5** y **CSS3**, manteniendo persistencia en memoria para garantizar simplicidad operativa y rapidez de despliegue sin depender de motores de bases de datos externos. La calidad del software se verificó mediante **10 pruebas automatizadas con JUnit 5 y MockMvc** (100 % aprobadas, 0 fallos) y su portabilidad se validó empaquetando y ejecutando el sistema en un contenedor **Docker** multi-etapa bajo **Docker Desktop**.

---

## 3. Diseño del proyecto

### 3.1 Arquitectura por capas

El sistema aplica el patrón arquitectónico **MVC (Modelo-Vista-Controlador)** complementado con separación de responsabilidades en cuatro paquetes principales dentro de `pe.edu.continental.restaurante`:

1. **Capa de Modelo (`modelo`)**:
   - `Pedido`: entidad de dominio que encapsula identificador, número de mesa, nombre del plato, cantidad, precio unitario, cálculo exacto con `BigDecimal` del `importeTotal`, marca de tiempo (`fechaRegistro`) y transición controlada de estado mediante `marcarComoListo()`.
   - `EstadoPedido`: enumeración con los estados `PENDIENTE` y `LISTO`.
   - `PlatoCarta`: registro inmutable (`record`) para representar platos sugeridos con sus precios.
   - `PedidoForm`: objeto de transferencia para formulario con anotaciones de Jakarta Bean Validation (`@NotNull`, `@NotBlank`, `@Min`, `@Max`, `@DecimalMin`).
2. **Capa de Repositorio (`repositorio`)**:
   - `PedidoRepository` y `EnMemoriaPedidoRepository`: almacenamiento en memoria seguro para hilos concurrentes mediante `ConcurrentHashMap<Long, Pedido>` y generador secuencial `AtomicLong`.
3. **Capa de Servicio (`servicio`)**:
   - `PedidoService`: concentra las reglas de negocio (validación defensiva de rangos y campos obligatorios, registro de pedidos, consulta filtrada por estado `PENDIENTE` / `LISTO`, cambio de estado y suma del importe general).
4. **Capa de Controlador y Vistas (`controlador` + `templates`)**:
   - `PedidoController` (`GET /`, `GET /pedidos`, `POST /pedidos`) y `CocinaController` (`GET /cocina`, `POST /cocina/{id}/listo`).
   - Plantillas Thymeleaf `pedidos.html` y `cocina.html` estilizadas con `estilos.css` responsivo y accesible.

### 3.2 Flujo funcional

```text
[Salón: Formulario /pedidos]
       │ (Valida mesa, plato, cantidad, precio y calcula importeTotal)
       ▼
[Pedido registrado con estado PENDIENTE]
       │
       ▼
[Cocina: Panel /cocina lista platos PENDIENTE]
       │ (Acción POST /cocina/{id}/listo)
       ▼
[Pedido actualizado a estado LISTO en Cocina y Salón]
```

---

## 4. Planificación de actividades y recursos

### 4.1 Secuencia de fases ejecutadas

| Fase | Actividad principal | Entregable verificable |
| :--- | :--- | :--- |
| **1. Diagnóstico** | Inspección del repositorio clonado, JDK, Maven, Docker y puertos locales | Diagnóstico real del entorno Windows + PowerShell |
| **2. Gestión Git** | Verificación de `main` y creación de la rama de trabajo `develop` | Ramas `main` y `develop` configuradas localmente |
| **3. Desarrollo Web** | Implementación de capas Java/Spring Boot y vistas HTML/CSS con Thymeleaf | Aplicación compilable con `--release 17` |
| **4. Pruebas** | Creación y ejecución de pruebas unitarias y MVC con JUnit 5 | 10 pruebas ejecutadas y aprobadas con Maven |
| **5. Contenedorización** | Elaboración de `Dockerfile` multi-etapa, `.dockerignore` y prueba HTTP | Imagen `restaurante-web:1.0.0` y contenedor validado |
| **6. Documentación** | Redacción de `README.md`, informe técnico y lista de evidencias | Documentación técnica en `docs/` |
| **7. Verificación final** | Re-ejecución de pruebas, verificación local/Docker y revisión de Git | Proyecto listo para entrega y `git push` |

### 4.2 Recursos técnicos empleados

- **Hardware / SO**: Estación de trabajo Windows con WSL2 habilitado (12 CPUs lógicos, ~7.4 GiB asignados a Docker Desktop).
- **Entorno de desarrollo**: Google Antigravity IDE con terminal PowerShell.
- **Herramientas base**: OpenJDK Temurin 21.0.12.1 LTS (compilando hacia bytecode Java 17), Apache Maven 3.9.15 + Maven Wrapper, Git y Docker Desktop 29.8.0.

---

## 5. Experimentación: objetivos, procedimientos, pruebas y resultados reales

### 5.1 Objetivos de experimentación
1. Comprobar que el cálculo de importes totales y las reglas de validación rechacen entradas inválidas y procesen correctamente pedidos válidos.
2. Comprobar que el módulo de cocina liste únicamente pedidos `PENDIENTE` y cambie su estado a `LISTO`.
3. Verificar que la aplicación empaquetada en Docker responda peticiones HTTP reales de extremo a extremo.

### 5.2 Procedimiento ejecutado
1. Ejecución de compilación limpia y pruebas automatizadas mediante `mvn test`.
2. Construcción de imagen Docker con `docker build -t restaurante-web:1.0.0 .`.
3. Arranque del contenedor y envío de solicitudes HTTP reales (`GET /pedidos`, `POST /pedidos`, `GET /cocina` y `POST /cocina/1/listo`) mediante `Invoke-WebRequest` en PowerShell.

### 5.3 Resultados reales obtenidos (verificados)

#### A. Pruebas automatizadas con Maven y JUnit 5

| Suite de prueba | Tipo | Pruebas ejecutadas | Aprobadas | Fallidas | Errores |
| :--- | :--- | :---: | :---: | :---: | :---: |
| `PedidoServiceTest` | Unitaria (JUnit 5) | 7 | 7 | 0 | 0 |
| `RestauranteControladoresTest` | Integración Web (MockMvc) | 3 | 3 | 0 | 0 |
| **Total real (`mvn test`)** | **Automatizadas** | **10** | **10** | **0** | **0** |

Casos verificados en `PedidoServiceTest`:
1. Registro válido (Mesa 4, `"Lomo Saltado"`, cantidad 3, precio `S/ 32.00`) verificando estado `PENDIENTE` e importe total exacto de `S/ 96.00`.
2. Rechazo de mesas fuera de rango (`0` y `51`).
3. Rechazo de nombre de plato vacío o en blanco.
4. Rechazo de cantidad `0` o precio unitario `0.00`.
5. Consulta de pendientes en cocina (2 pedidos) y transición del primero a `LISTO`.
6. Excepción `NoSuchElementException` al intentar marcar como `LISTO` un pedido inexistente (`999L`).
7. Suma acumulada exacta de múltiples pedidos (`S/ 64.00 + S/ 15.00 = S/ 79.00`).

#### B. Prueba funcional sobre contenedor Docker en ejecución
- Arranque del servidor embebido Apache Tomcat 10.1.40 sobre **Java 17.0.21.1** dentro del contenedor en ~3.95 segundos.
- `GET /pedidos` → Código HTTP `200 OK`.
- `POST /pedidos` (`numeroMesa=7`, `plato=Lomo Saltado`, `cantidad=2`, `precioUnitario=32.00`) → Código HTTP `200 OK` tras redirección, mostrando `Lomo Saltado` e importe `S/ 64.00`.
- `GET /cocina` → Código HTTP `200 OK`, visualizando el pedido pendiente con acción `Marcar como LISTO`.
- `POST /cocina/1/listo` → Código HTTP `200 OK` tras redirección, moviendo el pedido a la sección de platos con estado `LISTO`.

---

## 6. Comparación breve de metodologías y herramientas

| Criterio | Alternativa elegida | Alternativa descartada | Justificación técnica para este proyecto |
| :--- | :--- | :--- | :--- |
| **Enfoque de trabajo** | Incremental por fases (Gitflow simplificado `main`/`develop`) | Desarrollo monolítico sin ramas ni pruebas intermedias | Permite validar cada entregable (código, pruebas, Docker y documentación) con commits trazables y reversibles. |
| **Renderizado Web** | **Spring Boot + Thymeleaf (SSR)** | SPA separada (React/Angular + API REST) | Reduce la complejidad accidental: un solo artefacto `.jar` sirve vistas HTML y lógica de negocio sin requerir dos servidores. |
| **Almacenamiento** | **Repositorio en memoria (`ConcurrentHashMap`)** | Base de datos relacional externa (MySQL/PostgreSQL) | Cumple el alcance académico solicitado sin dependencias externas, facilitando pruebas rápidas y ejecución inmediata en Docker. |
| **Empaquetado Docker** | **Construcción multi-etapa (Maven JDK 17 → JRE 17)** | Imagen única con JDK y código fuente | Separa la compilación de la ejecución, generando una imagen final más limpia, segura y ligera (solo JRE y `app.jar`). |

---

## 7. Gestión de versiones con Git

Se implementó un flujo ordenado basado en dos ramas principales sobre el repositorio local `D:\ProyectoRestaurante\restaurante-web` vinculado al remoto `https://github.com/46797116-ship-it/restaurante-web.git`:

- **`main`**: conserva la línea base estable a partir del commit inicial del repositorio (`c56cdad Initial commit`), lista para recibir la fusión final o publicarse junto con `develop`.
- **`develop`**: rama de integración creada a partir de `main` donde se registraron commits separados por cada unidad funcional completada:
  1. Implementación de la aplicación web Spring Boot (modelo, repositorio, servicio, controladores, vistas Thymeleaf y Maven Wrapper).
  2. Incorporación de pruebas unitarias y de controladores con JUnit 5.
  3. Configuración de `Dockerfile` multi-etapa y `.dockerignore`.
  4. Actualización de `README.md`, informe técnico y lista de evidencias.

Esta separación evita commits masivos difíciles de auditar y facilita la revisión académica del historial real de construcción.

---

## 8. Docker y procedimiento de ejecución

El archivo `Dockerfile` utiliza dos etapas claramente diferenciadas:
1. **Etapa `build` (`maven:3.9.9-eclipse-temurin-17`)**: descarga dependencias a partir de `pom.xml` (aprovechando caché de capas de Docker) y ejecuta `mvn -B clean package -DskipTests` para generar `target/restaurante-web.jar`.
2. **Etapa de ejecución (`eclipse-temurin:17-jre-jammy`)**: copia únicamente el artefacto `restaurante-web.jar` como `/app/app.jar`, expone el puerto `8080` y define `ENTRYPOINT ["java", "-jar", "/app/app.jar"]`.

El archivo `.dockerignore` excluye `target/`, `.git/`, configuraciones del IDE y archivos de documentación para acelerar el envío del contexto de construcción al demonio de Docker (~54 KB transferidos).

Comandos verificados:
```powershell
docker build -t restaurante-web:1.0.0 .
docker run -d --name restaurante-web -p 8080:8080 restaurante-web:1.0.0
```
*(O `-p 8085:8080` cuando el puerto `8080` del anfitrión se encuentra ocupado por otro servicio).*

---

## 9. Análisis de resultados y problemas resueltos

Durante el diagnóstico, desarrollo y despliegue se identificaron y resolvieron tres situaciones técnicas reales:

1. **Ausencia de `mvn` en la variable `PATH` global de Windows**:
   - *Problema*: Al ejecutar `mvn -version` en PowerShell, el comando no era reconocido globalmente.
   - *Solución*: Se localizó la instalación existente en `C:\apache-maven-3.9.15-bin\apache-maven-3.9.15\bin\mvn.cmd` y además se generó el **Maven Wrapper (`mvnw` y `mvnw.cmd`)** dentro del repositorio para que cualquier entorno pueda compilar y probar el proyecto sin configurar manualmente el `PATH`.
2. **Compatibilidad entre JDK 21 local y requisito Java 17**:
   - *Problema*: El entorno Windows tenía instalado OpenJDK Temurin 21.0.12.1 LTS, mientras que el estándar del proyecto exigía Java 17.
   - *Solución*: Se configuró `<java.version>17</java.version>` en `pom.xml` (que instruye a `javac` con `--release 17`) y se utilizó `eclipse-temurin:17` tanto en la compilación como en la ejecución del contenedor Docker, garantizando compatibilidad estricta con Java 17.
3. **Puerto `8080` ocupado en el host por otro contenedor preexistente**:
   - *Problema*: Al ejecutar `docker run -d --name restaurante-web -p 8080:8080 restaurante-web:1.0.0`, Docker devolvió `Bind for 127.0.0.1:8080 failed: port is already allocated` debido a que el contenedor `aqualytics-nginx-1` ocupaba `127.0.0.1:8080`.
   - *Solución*: Respetando los contenedores preexistentes del equipo, se publicó el puerto interno `8080` del contenedor hacia el puerto libre `8085` del host (`-p 8085:8080`) y además se parametrizó `server.port=${PORT:8080}` en `application.properties` para permitir pruebas locales simultáneas sin conflictos de puerto.

---

## 10. Conclusiones y recomendaciones

### Conclusiones
- Se construyó satisfactoriamente una aplicación web completa en Java 17 y Spring Boot que cubre el ciclo operativo de registro de pedidos por mesa, validación de datos, cálculo exacto de importes y gestión de platos pendientes/listos en cocina.
- La arquitectura en capas (`modelo`, `repositorio`, `servicio`, `controlador`) permitió aislar la lógica de negocio y verificarla mediante **10 pruebas automatizadas en JUnit 5** sin depender de infraestructura externa.
- El uso de un `Dockerfile` multi-etapa aseguró una construcción reproducible con Maven + JDK 17 y un entorno de ejecución ligero en JRE 17, comprobado mediante peticiones HTTP reales.

### Recomendaciones
- Para evolucionar el sistema hacia un entorno productivo, reemplazar `EnMemoriaPedidoRepository` por una implementación con **Spring Data JPA** conectada a PostgreSQL o MySQL sin necesidad de alterar los controladores ni las reglas de `PedidoService` gracias al desacoplamiento mediante la interfaz `PedidoRepository`.
- Integrar un flujo de integración continua (GitHub Actions) que ejecute automáticamente `./mvnw test` y `docker build` en cada *pull request* hacia `develop` y `main`.
- Incorporar autenticación por roles (mesero / cocina / administrador) con Spring Security cuando el sistema se despliegue en una red compartida del restaurante.
