# Microservicios - Banco (Instrucciones de ejecución desde PowerShell)

Resumen
-------
Este repositorio contiene un conjunto de microservicios HTTP escritos en Java (API REST ligera usando `com.sun.net.httpserver`) y una interfaz web estática en la carpeta `ClienteWeb`. Los microservicios usan una base de datos SQLite `Banco.db` para cuentas, movimientos y transferencias.

Estructura relevante
- `Microservicios/Microservicios/src/main/java/com/banco/microservicios/` : código Java de los microservicios.
- `Microservicios/Microservicios/Banco.db` : base de datos SQLite con tablas `Cuentas`, `Movimientos`, `Transferencias`.
- `Microservicios/ClienteWeb/` : frontend (HTML/CSS/JS) que consume los microservicios.

Puertos usados por los microservicios
- `LoginService` -> puerto `8081` (ruta `/login`)
- `AccountService` -> puerto `8082` (ruta `/saldo`)
- `TransactionService` -> puerto `8083` (rutas `/deposito`, `/retiro`, `/transferencia`)
- `ConcurrencyService` -> puerto `8084` (rutas `/acceso`, `/liberar`)

Requisitos (PowerShell en Windows)
- Java JDK instalado (recomendado JDK 22, o mínimo la versión usada para compilar en tu entorno). Comprueba con:

```powershell
java -version
mvn -v
```

- Apache Maven instalado y en `PATH`.
- Python (opcional) o Node si quieres servir el frontend con un servidor estático.

Compilar el backend
--------------------
1. Abre PowerShell y sitúate en la carpeta del módulo backend:

```powershell
cd "Microservicios\Microservicios"
```

2. Compila y genera el JAR (y las clases compiladas):

```powershell
mvn clean package
```

3. Copia las dependencias para ejecutar con `java -cp` (opcional, recomendado para ejecución directa):

```powershell
mvn dependency:copy-dependencies -DoutputDirectory=target\dependency
```

Cómo ejecutar los microservicios (desde PowerShell)
-------------------------------------------------
Hay dos enfoques: (A) ejecutar las clases compiladas con `java -cp` (recomendado) o (B) usar `mvn exec:java` (requiere plugin configurado). Aquí el más fiable:

Opción A — Ejecutar con `java -cp` (recomendado)
- Abre una terminal PowerShell por cada microservicio (cada servicio debe correr en su propia sesión):

```powershell
cd "Microservicios\Microservicios"

# LoginService (puerto 8081)
java -cp "target\classes;target\dependency\*" com.banco.microservicios.LoginService

# En otra terminal:
java -cp "target\classes;target\dependency\*" com.banco.microservicios.AccountService

# En otra terminal:
java -cp "target\classes;target\dependency\*" com.banco.microservicios.TransactionService

# En otra terminal:
java -cp "target\classes;target\dependency\*" com.banco.microservicios.ConcurrencyService
```

- Nota: en Windows el separador de classpath es `;`. Asegúrate de haber corrido `mvn dependency:copy-dependencies` para poblar `target\dependency`.

Opción B — Usar Maven `exec:java` (si prefieres)
- Forma correcta (pasando `-Dexec.mainClass` antes del goal `exec:java`):

```powershell
cd "Microservicios\Microservicios"
mvn -Dexec.mainClass=com.banco.microservicios.LoginService exec:java
```

Si recibes un error del tipo "Unknown lifecycle phase .mainClass=..." asegúrate de usar la sintaxis `mvn -Dexec.mainClass=... exec:java`.

Servir el frontend (desde PowerShell)
-----------------------------------
Es mejor servir los archivos estáticos con un servidor simple en lugar de abrir `file://` para evitar problemas con fetch/XHR.

Con Python (recomendado si está instalado):

```powershell
cd "Microservicios\ClienteWeb"
python -m http.server 8000

# Abrir en el navegador:
# http://localhost:8000/html/index.html
```

Con Node (http-server):

```powershell
npm install -g http-server
cd "Microservicios\ClienteWeb"
http-server -p 8000
```

Credenciales de prueba (en `Banco.db`)
-------------------------------------
Las cuentas disponibles en la base de datos de ejemplo son:

- `1234567890`  NIP `1234`  Saldo `3934.0`
- `2468024680`  NIP `2468`  Saldo `6650.0`
- `3692581470`  NIP `3692`  Saldo `6348.3`
- `4826048260`  NIP `4826`  Saldo `1.8`
- `6284062840`  NIP `6284`  Saldo `1000000.1`

Probar desde PowerShell (ejemplos)
----------------------------------
Login (POST):

```powershell
Invoke-RestMethod -Uri "http://localhost:8081/login" -Method Post -Body (@{numero='1234567890'; nip=1234} | ConvertTo-Json) -ContentType "application/json"
```

Consultar saldo (GET):

```powershell
Invoke-RestMethod -Uri "http://localhost:8082/saldo?cuenta=1234567890" -Method Get
```

Depositar (POST):

```powershell
Invoke-RestMethod -Uri "http://localhost:8083/deposito" -Method Post -Body (@{cuenta='1234567890'; monto=100} | ConvertTo-Json) -ContentType "application/json"
```

Pruebas completas (PowerShell) — comandos y respuestas esperadas
--------------------------------------------------------------
Usa los siguientes comandos desde PowerShell para probar cada endpoint. Si quieres capturar el código de estado y el contenido incluso en respuestas de error, usa `Invoke-WebRequest` y revisa la propiedad `StatusCode` y el contenido.

- Login (POST) — autenticar usuario

```powershell
# Éxito esperado (200) -> contiene "Autenticacion Exitosa"
Invoke-RestMethod -Uri "http://localhost:8081/login" -Method Post -Body (@{numero='1234567890'; nip=1234} | ConvertTo-Json) -ContentType "application/json"

# Resultado con código y cuerpo (incluye errores 401 si falla):
try { Invoke-RestMethod -Uri "http://localhost:8081/login" -Method Post -Body (@{numero='0000'; nip=0} | ConvertTo-Json) -ContentType "application/json" }
catch { $_.Exception.Response | Select-Object StatusCode, StatusDescription }
```

- Consultar saldo (GET)

```powershell
# Respuesta 200 con el número del saldo (texto con número) o 404 si no existe
Invoke-RestMethod -Uri "http://localhost:8082/saldo?cuenta=1234567890" -Method Get

# Ver código de estado con Invoke-WebRequest
(Invoke-WebRequest -Uri "http://localhost:8082/saldo?cuenta=1234567890" -UseBasicParsing).StatusCode
```

- Actualizar saldo (POST) — endpoint usado internamente en operaciones, puedes probarlo directamente

```powershell
Invoke-RestMethod -Uri "http://localhost:8082/saldo" -Method Post -Body (@{cuenta='1234567890'; nuevoSaldo=5000.0} | ConvertTo-Json) -ContentType "application/json"
# Respuesta: 200 -> "Saldo actualizado correctamente" o 404 -> "Error: cuenta no encontrada"
```

- Depósito (POST)

```powershell
Invoke-RestMethod -Uri "http://localhost:8083/deposito" -Method Post -Body (@{cuenta='1234567890'; monto=100} | ConvertTo-Json) -ContentType "application/json"
# Respuestas esperadas:
# 200 -> "Depósito exitoso. Nuevo saldo: $<valor>"
# 404 -> "Cuenta no encontrada"
# 500 -> "Error al actualizar saldo"
```

- Retiro (POST)

```powershell
Invoke-RestMethod -Uri "http://localhost:8083/retiro" -Method Post -Body (@{cuenta='1234567890'; monto=50} | ConvertTo-Json) -ContentType "application/json"
# Posibles respuestas:
# 200 -> "Retiro exitoso. Nuevo saldo: $<valor>"
# 400 -> "Saldo insuficiente"
# 404 -> "Cuenta no encontrada"
# 423 -> "La cuenta está en uso. Intente más tarde."
```

- Transferencia (POST)

```powershell
Invoke-RestMethod -Uri "http://localhost:8083/transferencia" -Method Post -Body (@{cuentaOrigen='1234567890'; cuentaDestino='2468024680'; monto=200} | ConvertTo-Json) -ContentType "application/json"
# Respuestas:
# 200 -> "Transferencia exitosa"
# 400 -> "Saldo insuficiente o monto inválido"
# 404 -> "Cuenta origen o destino no encontrada"
# 423 -> "Cuenta origen/destino en uso. Intente más tarde."
```

- Solicitar acceso (concurrencia) — probar funcionamiento de bloqueo manualmente

```powershell
Invoke-RestMethod -Uri "http://localhost:8084/acceso" -Method Post -Body (@{cuenta='1234567890'} | ConvertTo-Json) -ContentType "application/json"
# Respuesta 200 -> "ACCESO_CONCEDIDO"; 423 -> "CUENTA_EN_USO"
```

- Liberar acceso (concurrencia)

```powershell
Invoke-RestMethod -Uri "http://localhost:8084/liberar" -Method Post -Body (@{cuenta='1234567890'} | ConvertTo-Json) -ContentType "application/json"
# Respuesta 200 -> "ACCESO_LIBERADO"
```

Consejos para depuración
- Si `Invoke-RestMethod` arroja excepción en PowerShell cuando hay error HTTP, usa `Invoke-WebRequest -UseBasicParsing` dentro de un `try/catch` para inspeccionar `StatusCode` y `Content`.
- Para ver cabeceras y respuesta cruda con PowerShell:

```powershell
$r = Invoke-WebRequest -Uri 'http://localhost:8083/deposito' -Method Post -Body (@{cuenta='1234567890'; monto=100} | ConvertTo-Json) -ContentType 'application/json' -UseBasicParsing
$r.StatusCode
$r.Content
```

Notas sobre la base de datos
---------------------------
- El archivo SQLite `Banco.db` está en `Microservicios/Microservicios` y es accedido por JDBC: `jdbc:sqlite:Banco.db`.
- Si quieres apuntar a una ruta diferente usa ruta absoluta en `BaseDatos.java` o copia `Banco.db` en la raíz del módulo (ya está incluida en el repo).

Generar JAR ejecutable (opcional)
---------------------------------
Si prefieres ejecutar cada servicio con `java -jar`, puedes configurar `maven-shade-plugin` para generar un "fat jar". Ejemplo de uso (añadir al `pom.xml` en el build/plugins):

```xml
<plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-shade-plugin</artifactId>
  <version>3.5.0</version>
  <executions>
    <execution>
      <phase>package</phase>
      <goals>
        <goal>shade</goal>
      </goals>
      <configuration>
        <transformers>
          <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
            <mainClass>com.banco.microservicios.LoginService</mainClass>
          </transformer>
        </transformers>
      </configuration>
    </execution>
  </executions>
</plugin>
```

Luego `mvn clean package` generará un JAR ejecutable en `target/` que puedes lanzar con `java -jar target/tu-artifact.jar`. Repite la configuración cambiando `mainClass` para cada servicio o crea perfiles.

Solución de problemas comunes
----------------------------
- 404 en frontend: asegúrate de servir `ClienteWeb` con `python -m http.server 8000` y abre `http://localhost:8000/html/index.html`.
- 404 en API: revisa que el microservicio correspondiente esté arrancado y que usas el puerto correcto (8081–8084).
- Error de conexión al DB: asegúrate de que `Banco.db` esté en la carpeta correcta y que la ruta en `BaseDatos.java` coincida.
- Puerto ocupado: usa `netstat -ano | findstr :8081` para ver si otro proceso usa el puerto.

Siguientes pasos sugeridos
-------------------------
- Ejecutar los 4 servicios en terminales separadas (ver sección ejecución).
- Servir el frontend y probar las operaciones con las credenciales de prueba.
- Si quieres, puedo preparar `fat-jars` automáticos para cada servicio y añadir scripts `run-*.ps1` para arrancarlos fácilmente.

Contacto
--------
Si quieres que adapte el `pom.xml` para generar JARs ejecutables o te haga scripts PowerShell para arrancar los 4 servicios en background, dime y lo preparo.

---
Archivo generado automáticamente por el asistente. Ruta: `Microservicios/Microservicios/README.md`
