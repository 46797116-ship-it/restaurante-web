# Guía Rápida de Ejecución para el Docente (`restaurante-web`)

**Universidad Continental — Evaluación Final de Construcción de Software (NRC 36866)**  
- **Estudiante**: Ronald Junior Sánchez Baldeon  
- **Docente**: Waldyr Fredy Cerron Valverde  

Este paquete contiene el código fuente del **Sistema Web de Registro de Pedidos y Gestión de Cocina**, desarrollado con **Java 17**, **Spring Boot 3.4.5** y **Thymeleaf**, con almacenamiento en memoria (sin requerir base de datos externa).

---

## 1. Requisitos únicos en Windows

1. Tener instalado **Java JDK 17 o superior** (por ejemplo JDK 17 o JDK 21).  
   Puede comprobarlo abriendo **PowerShell** o **Símbolo del sistema (CMD)** y ejecutando:
   ```powershell
   java -version
   ```
   *(Si `mvnw.cmd` solicitara la variable `JAVA_HOME`, asegúrese de que apunte a la carpeta de su JDK, por ejemplo `C:\Program Files\Eclipse Adoptium\jdk-21...` o `C:\Program Files\Java\jdk-17...`).*
2. **Conexión a Internet en la primera ejecución**: no necesita instalar Maven manualmente; el proyecto incluye **Maven Wrapper (`mvnw.cmd`)**, que descargará automáticamente Maven y las librerías de Spring Boot la primera vez.

---

## 2. Cómo abrir y ejecutar la aplicación paso a paso

### Paso 1: Descomprimir y abrir terminal en la carpeta del proyecto
1. Extraiga el archivo `Restaurante_Web_Final.zip` en cualquier ubicación de su equipo.
2. Ingrese a la carpeta extraída `restaurante-web` (donde se encuentran `pom.xml` y `mvnw.cmd`) y abra allí **PowerShell** o **CMD**.

### Paso 2: Iniciar el servidor web
En **PowerShell**, ejecute:
```powershell
.\mvnw.cmd spring-boot:run
```
*(Si utiliza **CMD** clásico, escriba `mvnw.cmd spring-boot:run`. Si prefiere abrir el proyecto en un IDE como IntelliJ IDEA, NetBeans, Eclipse o VS Code, puede ejecutar directamente la clase principal **`restaurante.app.RestauranteWebApplication`** ubicada en `src/main/java/restaurante/app/RestauranteWebApplication.java`).*

Espere unos segundos hasta ver en consola el mensaje:
`Started RestauranteWebApplication in ... seconds`

### Paso 3: Probar en el navegador
Abra su navegador web e ingrese a:
- **Registro de Pedidos (Salón)**: http://localhost:8080/pedidos
- **Gestión de Cocina**: http://localhost:8080/cocina

> **Nota sobre los datos**: Al trabajar con un repositorio en memoria, los pedidos se conservan mientras la aplicación esté encendida y se reinician al detener el servidor.

### Paso 4: Detener la aplicación
Presione **`Ctrl + C`** en la ventana de la terminal cuando termine la revisión.

---

## 3. ¿Qué hacer si el puerto `8080` ya está ocupado en su PC?

Por defecto, Spring Boot utiliza el puerto **`8080`**. Si otro programa en su computadora ya usa ese puerto (aparecerá el aviso `Port 8080 was already in use`), puede iniciarlo en cualquier otro puerto libre (por ejemplo **`8085`**) con un solo comando:

- **En PowerShell**:
  ```powershell
  $env:PORT=8085; .\mvnw.cmd spring-boot:run
  ```
- **En Símbolo del sistema (CMD)**:
  ```cmd
  set PORT=8085 && mvnw.cmd spring-boot:run
  ```

Luego abra en su navegador: **http://localhost:8085/pedidos**

---

## 4. Cómo ejecutar las 10 pruebas unitarias y de controladores (JUnit 5)

Para comprobar automáticamente las validaciones, el cálculo de importes y el flujo de cocina:

```powershell
.\mvnw.cmd clean test
```

Resultado esperado al finalizar:
`Tests run: 10, Failures: 0, Errors: 0, Skipped: 0 — BUILD SUCCESS`

---

## 5. Archivos principales incluidos en esta entrega

- `src/main/java/restaurante/app/RestauranteWebApplication.java`: Clase principal de arranque de Spring Boot (`restaurante.app.RestauranteWebApplication`).
- `src/main/`: Código fuente Java organizado en capas (`modelo`, `repositorio`, `servicio`, `controlador`) y vistas HTML/CSS con Thymeleaf (`pedidos.html`, `cocina.html`).
- `src/test/`: Suite de 10 pruebas automatizadas con JUnit 5 (`PedidoServiceTest` y `RestauranteControladoresTest`).
- `docs/INFORME_TECNICO.md`: Informe técnico de referencia del proyecto.
- `README.md`: Documentación general del repositorio.
