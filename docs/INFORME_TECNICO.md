# Informe Técnico — Evaluación Final de Construcción de Software

---

## 1. Portada y datos del proyecto

| Campo | Detalle |
| :--- | :--- |
| **Universidad** | Universidad Continental |
| **Curso / Asignatura** | Construcción de Software — Evaluación Final |
| **NRC** | 36866 |
| **Docente** | Waldyr Fredy Cerron Valverde |
| **Estudiante** | Ronald Junior Sánchez Baldeon |
| **Correo institucional** | `46797116@continental.edu.pe` |
| **Título del proyecto** | Sistema Web de Registro de Pedidos y Gestión de Cocina (`restaurante-web`) |
| **Repositorio remoto** | https://github.com/46797116-ship-it/restaurante-web |
| **Lugar y año** | Huancayo, 2026 |

---

## 2. Resumen ejecutivo

El presente proyecto implementa una aplicación web ligera y funcional orientada a la operación diaria de un restaurante, enfocada en resolver la comunicación entre el salón (toma de comandas por mesa) y el área de cocina (preparación y despacho de platos). El sistema permite registrar pedidos indicando número de mesa, plato, cantidad y precio unitario, aplicando validaciones en servidor y calculando automáticamente el importe total de cada pedido y el acumulado general. Asimismo, ofrece un panel de cocina donde se visualizan los platos pendientes de preparación (`PENDIENTE`) y se actualiza su estado a `LISTO`.

La solución fue construida con **Java 17**, **Spring Boot 3.4.5**, **Maven** (mediante Maven Wrapper), **Thymeleaf**, **HTML5** y **CSS3**, manteniendo persistencia en memoria para garantizar simplicidad operativa y ejecución inmediata sin depender de motores de bases de datos externos. La calidad del software se verificó mediante **10 pruebas automatizadas con JUnit 5 y MockMvc** (100 % aprobadas, 0 fallos) y comprobaciones HTTP reales en entorno local.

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
| **1. Diagnóstico** | Inspección del repositorio clonado, JDK, Maven y puertos locales | Diagnóstico real del entorno Windows + PowerShell |
| **2. Gestión Git** | Verificación de `main` y trabajo estructurado sobre la rama `develop` | Ramas `main` y `develop` configuradas y sincronizadas |
| **3. Desarrollo Web** | Implementación de capas Java/Spring Boot y vistas HTML/CSS con Thymeleaf | Aplicación compilable con `--release 17` |
| **4. Pruebas** | Creación y ejecución de pruebas unitarias y MVC con JUnit 5 | 10 pruebas ejecutadas y aprobadas con Maven |
| **5. Documentación** | Redacción de `README.md`, `README_ENTREGA.md` e informe técnico | Documentación clara de uso y arquitectura |
| **6. Verificación final** | Ejecución limpia de pruebas, prueba HTTP local y empaquetado final | Proyecto verificado y listo para entrega |

### 4.2 Recursos técnicos empleados

- **Hardware / SO**: Estación de trabajo con sistema operativo Windows.
- **Entorno de desarrollo**: Google Antigravity IDE con terminal PowerShell.
- **Herramientas base**: OpenJDK Temurin 21.0.12.1 LTS (compilando hacia bytecode Java 17), Apache Maven 3.9.15 + Maven Wrapper (`mvnw.cmd`) y Git.

---

## 5. Experimentación: objetivos, procedimientos, pruebas y resultados reales

### 5.1 Objetivos de experimentación
1. Comprobar que el cálculo de importes totales y las reglas de validación rechacen entradas inválidas y procesen correctamente pedidos válidos.
2. Comprobar que el módulo de cocina liste únicamente pedidos `PENDIENTE` y cambie su estado a `LISTO`.
3. Verificar que la aplicación web ejecutada localmente responda las solicitudes HTTP de salón y cocina de extremo a extremo.

### 5.2 Procedimiento ejecutado
1. Ejecución de compilación limpia y pruebas automatizadas mediante `.\mvnw.cmd clean test`.
2. Inicio local de la aplicación Spring Boot y envío de solicitudes HTTP reales (`GET /pedidos`, `POST /pedidos`, `GET /cocina` y `POST /cocina/1/listo`) desde PowerShell.

### 5.3 Resultados reales obtenidos (verificados)

#### A. Pruebas automatizadas con Maven y JUnit 5

| Suite de prueba | Tipo | Pruebas ejecutadas | Aprobadas | Fallidas | Errores |
| :--- | :--- | :---: | :---: | :---: | :---: |
| `PedidoServiceTest` | Unitaria (JUnit 5) | 7 | 7 | 0 | 0 |
| `RestauranteControladoresTest` | Integración Web (MockMvc) | 3 | 3 | 0 | 0 |
| **Total real (`.\mvnw.cmd clean test`)** | **Automatizadas** | **10** | **10** | **0** | **0** |

Casos verificados en `PedidoServiceTest`:
1. Registro válido (Mesa 4, `"Lomo Saltado"`, cantidad 3, precio `S/ 32.00`) verificando estado `PENDIENTE` e importe total exacto de `S/ 96.00`.
2. Rechazo de mesas fuera de rango (`0` y `51`).
3. Rechazo de nombre de plato vacío o en blanco.
4. Rechazo de cantidad `0` o precio unitario `0.00`.
5. Consulta de pendientes en cocina (2 pedidos) y transición del primero a `LISTO`.
6. Excepción `NoSuchElementException` al intentar marcar como `LISTO` un pedido inexistente (`999L`).
7. Suma acumulada exacta de múltiples pedidos (`S/ 64.00 + S/ 15.00 = S/ 79.00`).

#### B. Verificación funcional HTTP en ejecución local
- `GET /pedidos` → Código HTTP `200 OK` (formulario y listado de pedidos cargados).
- `POST /pedidos` → Código HTTP `200 OK` tras redirección, calculando y mostrando el importe total en soles.
- `GET /cocina` → Código HTTP `200 OK`, visualizando los platos con estado `PENDIENTE`.
- `POST /cocina/1/listo` → Código HTTP `200 OK` tras redirección, actualizando el plato a estado `LISTO`.

---

## 6. Comparación breve de metodologías y herramientas

| Criterio | Alternativa elegida | Alternativa descartada | Justificación técnica para este proyecto |
| :--- | :--- | :--- | :--- |
| **Enfoque de trabajo** | Incremental por fases (`main` / `develop`) | Desarrollo monolítico sin ramas ni pruebas intermedias | Permite validar cada entregable (código, pruebas y simplificación) con commits trazables y ordenados. |
| **Renderizado Web** | **Spring Boot + Thymeleaf (SSR)** | SPA separada (React/Angular + API REST) | Reduce la complejidad accidental: un solo proyecto Java sirve vistas HTML y lógica de negocio sin requerir dos servidores. |
| **Almacenamiento** | **Repositorio en memoria (`ConcurrentHashMap`)** | Base de datos relacional externa (MySQL/PostgreSQL) | Cumple el alcance académico solicitado sin dependencias externas, facilitando pruebas rápidas y ejecución directa en cualquier PC. |
| **Construcción** | **Maven Wrapper (`mvnw.cmd`)** | Instalación manual obligatoria de Maven | Permite que el docente ejecute el proyecto y las pruebas en Windows teniendo únicamente Java 17+ instalado. |

---

## 7. Gestión de versiones con Git

Se implementó un flujo ordenado basado en dos ramas principales sobre el repositorio `https://github.com/46797116-ship-it/restaurante-web.git`:

- **`main`**: rama principal estable donde se integraron los avances verificados mediante Pull Request.
- **`develop`**: rama de desarrollo activo donde se registraron commits separados en español para la implementación de la aplicación web, la incorporación de las 10 pruebas JUnit 5, la documentación y la simplificación final del entregable local.

---

## 8. Análisis de resultados y problemas resueltos

Durante el diagnóstico y construcción se identificaron y resolvieron tres situaciones técnicas reales:

1. **Ausencia de `mvn` en la variable `PATH` global de Windows**:
   - *Problema*: Al ejecutar `mvn -version` en PowerShell, el comando no estaba registrado de forma global.
   - *Solución*: Se generó e incluyó **Maven Wrapper (`mvnw` y `mvnw.cmd`)** dentro del repositorio para que el proyecto pueda compilarse, probarse y ejecutarse directamente sin requerir configuración manual del `PATH` de Maven.
2. **Compatibilidad entre JDK 21 local y requisito Java 17**:
   - *Problema*: El entorno de desarrollo contaba con OpenJDK Temurin 21.0.12.1 LTS, mientras que el estándar académico requería Java 17.
   - *Solución*: Se definió `<java.version>17</java.version>` en `pom.xml` (compilación con `--release 17`), asegurando compatibilidad tanto en equipos con JDK 17 como con versiones LTS superiores.
3. **Flexibilidad de puerto local (`8080` ocupado por otros procesos)**:
   - *Problema*: En equipos de desarrollo o evaluación el puerto `8080` puede estar ocupado por otro servicio local.
   - *Solución*: Se configuró `server.port=${PORT:8080}` en `application.properties`, manteniendo `8080` por defecto pero permitiendo cambiar de puerto al instante (`$env:PORT=8085; .\mvnw.cmd spring-boot:run`) sin editar archivos de código.

---

## 9. Conclusiones y recomendaciones

### Conclusiones
- Se construyó satisfactoriamente una aplicación web sencilla, ordenada y funcional en Java 17 y Spring Boot que cubre el registro de pedidos por mesa, validación de entradas, cálculo exacto de importes y gestión de platos pendientes y listos en cocina.
- La arquitectura en capas (`modelo`, `repositorio`, `servicio`, `controlador`) permitió aislar las reglas de negocio y verificarlas mediante **10 pruebas automatizadas en JUnit 5** con 100 % de aprobación.
- La inclusión de Maven Wrapper (`mvnw.cmd`) e instrucciones claras en `README_ENTREGA.md` facilita que el docente ejecute y evalúe el sistema localmente en pocos pasos.

### Recomendaciones
- Si en el futuro se requiere persistencia permanente, basta con añadir una implementación con **Spring Data JPA** de la interfaz `PedidoRepository`, manteniendo intactos `PedidoService` y los controladores web.
- Incorporar perfiles de usuario (salón y cocina) mediante Spring Security en caso de evolucionar el prototipo hacia un despliegue en red local de restaurante.
