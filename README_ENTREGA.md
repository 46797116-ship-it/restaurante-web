# Guía Rápida de Ejecución para el Docente (`restaurante-web`)

**Universidad Continental — Evaluación Final de Construcción de Software (NRC 36866)**  
- **Estudiante**: Ronald Junior Sánchez Baldeon  
- **Docente**: Waldyr Fredy Cerron Valverde  

Este paquete contiene el código fuente del **Sistema Web de Registro de Pedidos y Gestión de Cocina**, desarrollado con **Java 17**, **Spring Boot 3.4.5**, **Maven** y **Thymeleaf**, con almacenamiento en memoria (sin requerir base de datos externa).

---

## 1. Requisitos previos en Windows

1. **Java JDK 17 o superior** instalado (por ejemplo JDK 17 o JDK 21).
2. **Conexión a Internet en la primera ejecución** para que Maven descargue automáticamente las dependencias de Spring Boot y JUnit 5.

---

## 2. Opción A (Principal): Abrir y ejecutar en IntelliJ IDEA Community

> **Nota para el docente**: Ejecutar directamente desde **IntelliJ IDEA Community** (o con Maven Wrapper) es la **opción principal y más directa**; no es necesario utilizar Docker, el cual se incluye únicamente como alternativa opcional para cumplir con la rúbrica.

1. Extraiga el archivo `Restaurante_Web_Final.zip` en su computadora.
2. En **IntelliJ IDEA Community**, vaya al menú **`File → Open...`**.
3. Navegue hasta la carpeta extraída **`restaurante-web`**, seleccione directamente el archivo **`pom.xml`** y haga clic en **`OK`** → **`Open as Project`** *(y `Trust Project` si se solicita)*.
   > **Importante**: Seleccione `restaurante-web\pom.xml` (o la carpeta `restaurante-web` donde está `pom.xml`), **no** una carpeta superior contenedora. Así IntelliJ importará automáticamente Maven, marcará `src/main/java` como *Sources Root* y `src/test/java` como *Test Sources Root*, y habilitará el botón verde **Run (`▶`)**.
4. Verifique el JDK si IntelliJ lo solicita:
   - En **`File → Project Structure... → Project`**, confirme que **SDK** sea **JDK 17 o superior** (ej. 17 o 21) y **Language level** esté en **`17`**.
5. Espere unos segundos a que finalice la barra inferior de *Importing Maven project / Indexing*.
6. En el panel izquierdo (*Project*), abra la clase principal:  
   `src/main/java/restaurante/app/RestauranteWebApplication.java`
7. Haga clic en el **botón verde `▶` (Run `'RestauranteWebApplication.main()'`)** ubicado junto a `public static void main(String[] args)`.
8. Cuando en la consola inferior aparezca `Started RestauranteWebApplication`, abra en su navegador:
   - **Registro de Pedidos (Salón)**: http://localhost:8080/pedidos
   - **Gestión de Cocina**: http://localhost:8080/cocina

*(Para ejecutar las 10 pruebas JUnit 5 desde IntelliJ: haga clic derecho sobre la carpeta `src/test/java` → **`Run 'All Tests'`**).*

---

## 3. Opción B: Ejecutar desde Terminal (PowerShell o CMD) con Maven Wrapper

Si prefiere ejecutarlo sin abrir un IDE (tampoco requiere tener Maven instalado globalmente):

1. Abra **PowerShell** o **CMD** dentro de la carpeta `restaurante-web` (donde se encuentran `pom.xml` y `mvnw.cmd`).
2. Inicie el servidor ejecutando:
   - En **PowerShell**:
     ```powershell
     .\mvnw.cmd spring-boot:run
     ```
   - En **CMD**:
     ```cmd
     mvnw.cmd spring-boot:run
     ```
3. Ingrese en su navegador a **http://localhost:8080/pedidos** y **http://localhost:8080/cocina**.
4. Para detener el servidor, presione **`Ctrl + C`** en la terminal.

---

## 4. ¿Qué hacer si el puerto `8080` ya está ocupado en su PC?

Por defecto el servidor usa el puerto **`8080`**. Si otro servicio en su computadora ocupa ese puerto (`Port 8080 was already in use`), puede cambiarlo a otro puerto libre (por ejemplo **`8085`**):

- **En PowerShell**:
  ```powershell
  $env:PORT=8085; .\mvnw.cmd spring-boot:run
  ```
- **En CMD**:
  ```cmd
  set PORT=8085 && mvnw.cmd spring-boot:run
  ```
- **En IntelliJ IDEA** *(solo si `8080` estuviera ocupado)*: agregue `server.port=8085` en `src/main/resources/application.properties` o defina la variable de entorno `PORT=8085` en *Run/Debug Configurations*.

Luego abra en su navegador: **http://localhost:8085/pedidos**

---

## 5. Ejecución de las 10 pruebas automatizadas (JUnit 5) por consola

```powershell
.\mvnw.cmd clean test
```

Resultado esperado:
`Tests run: 10, Failures: 0, Errors: 0, Skipped: 0 — BUILD SUCCESS`

---

## 6. Opción C (Alternativa opcional): Ejecución con Docker

El proyecto incluye un `Dockerfile` multi-etapa funcional (Maven + Java 17 → JRE 17). Su uso es completamente **opcional** si ya lo ejecuta desde IntelliJ IDEA o Maven Wrapper:

```powershell
docker build -t restaurante-web:1.0.0 .
docker run -d --name restaurante-web -p 8085:8080 restaurante-web:1.0.0
```
Acceso en navegador: **http://localhost:8085/pedidos** *(o publique `-p 8080:8080` si el puerto `8080` está libre)*.

Para detener y eliminar el contenedor de prueba:
```powershell
docker stop restaurante-web
docker rm restaurante-web
```

---

## 7. Estructura principal incluida en esta entrega

- `pom.xml`, `mvnw`, `mvnw.cmd` y `.mvn/`: Configuración de Maven (Java 17) y Maven Wrapper.
- `src/main/java/restaurante/app/RestauranteWebApplication.java`: Clase principal de ejecución (`main`).
- `src/main/java/restaurante/`: Paquetes `modelo`, `repositorio`, `servicio` y `controlador`.
- `src/main/resources/`: Configuración `application.properties`, estilos `estilos.css` y vistas Thymeleaf (`pedidos.html`, `cocina.html`).
- `src/test/java/restaurante/`: 10 pruebas con JUnit 5 (`PedidoServiceTest` y `RestauranteControladoresTest`).
- `Dockerfile` y `.dockerignore`: Configuración multi-etapa para ejecución opcional en contenedor.
- `docs/INFORME_TECNICO.md` y `README.md`: Documentación técnica y general del proyecto.
