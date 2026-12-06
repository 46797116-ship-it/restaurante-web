# Guía de Evidencias Pendientes (Capturas de Pantalla)

Lista concreta de capturas que debes tomar para sustentar tu **Evaluación Final de Construcción de Software** y adjuntarlas a tu entrega final junto con `docs/INFORME_TECNICO.md`.

---

## 1. En Google Antigravity (IDE y estructura del proyecto)

- [ ] **Captura 1.1 — Árbol completo del proyecto**: Panel explorador de archivos mostrando `D:\ProyectoRestaurante\restaurante-web` con los paquetes `controlador`, `modelo`, `repositorio`, `servicio`, las plantillas `pedidos.html` y `cocina.html`, la carpeta `test`, `Dockerfile`, `.dockerignore` y `docs/`.
- [ ] **Captura 1.2 — Código de negocio y pruebas**: Vista abierta de `PedidoService.java` y `PedidoServiceTest.java` evidenciando las validaciones y las pruebas con JUnit 5 (`@Test`, `assertEquals`, `assertThrows`).
- [ ] **Captura 1.3 — Configuración Maven y Docker**: Vista de `pom.xml` (mostrando `<java.version>17</java.version>` y dependencias de Spring Boot) y `Dockerfile` multi-etapa.

---

## 2. En la Terminal PowerShell (Ejecuciones reales)

Ejecuta estos comandos dentro de `D:\ProyectoRestaurante\restaurante-web` y captura la salida:

- [ ] **Captura 2.1 — Ejecución exitosa de pruebas JUnit 5**:
  ```powershell
  .\mvnw.cmd test
  ```
  *(Debe verse `Tests run: 10, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`).*
- [ ] **Captura 2.2 — Estado de ramas e historial Git**:
  ```powershell
  git status
  git branch -a
  git log --oneline --graph --all -10
  ```
  *(Debe verse la existencia de `main` y `develop` y los commits en español).*
- [ ] **Captura 2.3 — Construcción de imagen y contenedor Docker activo**:
  ```powershell
  docker build -t restaurante-web:1.0.0 .
  docker ps
  ```

---

## 3. En el Navegador Web (Flujo funcional de la aplicación)

> Si usas el contenedor actual sin detener `aqualytics-nginx-1`, abre `http://localhost:8085/pedidos`.  
> Si detienes `aqualytics-nginx-1` y levantas el contenedor en `8080:8080`, abre `http://localhost:8080/pedidos`.

- [ ] **Captura 3.1 — Formulario de Registro de Pedidos**: Vista `/pedidos` llenando un pedido nuevo (ejemplo: Mesa `5`, Plato `Ceviche Clásico`, Cantidad `2`, Precio unitario `35.00`, Importe estimado `S/ 70.00`).
- [ ] **Captura 3.2 — Validación de formulario**: Intento de enviar el formulario vacío o con cantidad `0`, mostrando los mensajes de validación en rojo bajo cada campo.
- [ ] **Captura 3.3 — Listado de pedidos registrados e indicadores**: Vista `/pedidos` tras registrar 2 o 3 pedidos, mostrando el mensaje verde de confirmación, el importe total acumulado y los pedidos con etiqueta `⏳ PENDIENTE`.
- [ ] **Captura 3.4 — Panel de Cocina con platos pendientes**: Vista `/cocina` mostrando los platos en la tabla *Platos Pendientes en Cocina* y el botón `✓ Marcar como LISTO`.
- [ ] **Captura 3.5 — Plato marcado como LISTO**: Vista `/cocina` después de pulsar `✓ Marcar como LISTO`, evidenciando la alerta de confirmación y el plato en la tabla *Platos Listos para Servir* con estado `✓ LISTO` (y opcionalmente regresar a `/pedidos` para mostrar que allí también aparece `✓ LISTO`).

---

## 4. En Docker Desktop (Interfaz gráfica)

- [ ] **Captura 4.1 — Pestaña Images**: Mostrando la imagen local `restaurante-web` con etiqueta `1.0.0`, su tamaño y fecha de creación.
- [ ] **Captura 4.2 — Pestaña Containers**: Mostrando el contenedor `restaurante-web` en estado **Running** con su puerto publicado (`8080:8080` o `8085:8080`).
- [ ] **Captura 4.3 — Logs del contenedor**: Haciendo clic en el contenedor `restaurante-web` dentro de Docker Desktop → pestaña **Logs**, donde se aprecia el banner de Spring Boot y `Tomcat started on port 8080 (http)`.

---

## 5. En GitHub (Después de autenticarte y subir cambios)

Una vez completes tu inicio de sesión en GitHub y ejecutes `git push -u origin main` y `git push -u origin develop`:

- [ ] **Captura 5.1 — Página principal del repositorio**: `https://github.com/46797116-ship-it/restaurante-web` mostrando el código subido y el `README.md` renderizado.
- [ ] **Captura 5.2 — Selector de ramas en GitHub**: Desplegable de *Branches* evidenciando ambas ramas remotas (`main` y `develop`).
- [ ] **Captura 5.3 — Historial de commits en GitHub**: Pestaña *Commits* de la rama `develop` mostrando los mensajes descriptivos en español.
