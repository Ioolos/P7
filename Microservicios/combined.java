/*
 DESGLOSE DE ARCHIVOS ENCONTRADOS
 --------------------------------
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\AccesoHandler.java -> AccesoHandler.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\AccountService.java -> AccountService.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\ActualizarSaldoDTO.java -> ActualizarSaldoDTO.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\BaseDatos.java -> BaseDatos.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\BloqueoManager.java -> BloqueoManager.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\ConcurrencyService.java -> ConcurrencyService.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\CuentaBloqueoDTO.java -> CuentaBloqueoDTO.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\Login.java -> Login.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\LoginHandler.java -> LoginHandler.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\LoginService.java -> LoginService.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\OperacionDTO.java -> OperacionDTO.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\OperacionHandler.java -> OperacionHandler.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\SaldoHandler.java -> SaldoHandler.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\TransactionService.java -> TransactionService.java
D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\TransferenciaDTO.java -> TransferenciaDTO.java
*/


// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\AccesoHandler.java -----

package com.banco.microservicios;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;

public class AccesoHandler implements HttpHandler {
    private final boolean esSolicitud;
    private final Gson gson = new Gson();

    public AccesoHandler(boolean esSolicitud) {
        this.esSolicitud = esSolicitud; // true = /acceso, false = /liberar
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(405, -1); // Método no permitido
            return;
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()));
        StringBuilder json = new StringBuilder();
        String linea;
        while ((linea = reader.readLine()) != null) {
            json.append(linea);
        }
        CuentaBloqueoDTO dto = gson.fromJson(json.toString(), CuentaBloqueoDTO.class);
        String cuenta = dto.getCuenta();
        String respuesta;
        int codigo;
        if (esSolicitud) {
            boolean concedido = BloqueoManager.obtenerAcceso(cuenta);
            if (concedido) {
                respuesta = "ACCESO_CONCEDIDO";
                codigo = 200;
            } else {
                respuesta = "CUENTA_EN_USO";
                codigo = 423; // Locked
            }
        } else {
            BloqueoManager.liberarAcceso(cuenta);
            respuesta = "ACCESO_LIBERADO";
            codigo = 200;
        }
        byte[] resp = respuesta.getBytes();
        exchange.sendResponseHeaders(codigo, resp.length);
        OutputStream os = exchange.getResponseBody();
        os.write(resp);
        os.close();
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\AccountService.java -----

package com.banco.microservicios;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class AccountService {
    public static void main(String[] args) {
        try {
            // Puerto 8082 para AccountService
            HttpServer server = HttpServer.create(new InetSocketAddress(8082), 0);

            // Ruta para operaciones de saldo
            server.createContext("/saldo", new SaldoHandler());

            server.setExecutor(null); // Usa el executor por defecto
            server.start();

            System.out.println("AccountService iniciado en http://localhost:8082/saldo");

        } catch (Exception e) {
            System.out.println("Error al iniciar AccountService: " + e.getMessage());
        }
    }
}




// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\ActualizarSaldoDTO.java -----

package com.banco.microservicios;

public class ActualizarSaldoDTO {
    private String cuenta;
    private double nuevoSaldo;
 
    public ActualizarSaldoDTO(String cuenta, double nuevoSaldo) {
        this.cuenta = cuenta;
        this.nuevoSaldo = nuevoSaldo;
    }

    // Getters y Setters
    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getNuevoSaldo() {
        return nuevoSaldo;
    }

    public void setNuevoSaldo(double nuevoSaldo) {
        this.nuevoSaldo = nuevoSaldo;
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\BaseDatos.java -----

package com.banco.microservicios;

import java.sql.*;

public class BaseDatos {
    private static final String BD = "jdbc:sqlite:Banco.db"; // Debes colocar el archivo auth.db en la raíz del proyecto o indicar ruta absoluta


    public static boolean validarCuenta(String numero, int nip) {
        String sql = "SELECT * FROM cuentas WHERE numero = ? AND nip = ?";
        try (Connection conn = DriverManager.getConnection(BD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numero);
            stmt.setInt(2, nip);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true si encuentra una coincidencia
        } catch (SQLException e) {
            System.out.println("Error en la base de datos: " + e.getMessage());
            return false;
        }
    }
    
    public static double consultarSaldo(String cuenta) {
        String sql = "SELECT saldo FROM Cuentas WHERE numero = ?";
        try (Connection conn = DriverManager.getConnection(BD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cuenta);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("saldo");
            } else {
                return -1; // Cuenta no encontrada
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar saldo: " + e.getMessage());
            return -1;
        }
    }

    public static boolean actualizarSaldo(String cuenta, double nuevoSaldo) {
        String sql = "UPDATE Cuentas SET saldo = ? WHERE numero = ?";
        try (Connection conn = DriverManager.getConnection(BD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, nuevoSaldo);
            stmt.setString(2, cuenta);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar saldo: " + e.getMessage());
            return false;
        }
    }
    
    public static void registrarMovimiento(String cuenta, String tipo, double monto) {
        String sql = "INSERT INTO Movimientos (cuenta, tipo, monto, fecha) VALUES (?, ?, ?, datetime('now'))";
        try (Connection conn = DriverManager.getConnection(BD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cuenta);
            stmt.setString(2, tipo);
            stmt.setDouble(3, monto);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al registrar movimiento: " + e.getMessage());
        }
    }

    public static void registrarTransferencia(String origen, String destino, double monto) {
        String sql = "INSERT INTO Transferencias (cuenta_origen, cuenta_destino, monto, fecha) VALUES (?, ?, ?, datetime('now'))";
        try (Connection conn = DriverManager.getConnection(BD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, origen);
            stmt.setString(2, destino);
            stmt.setDouble(3, monto);

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al registrar transferencia: " + e.getMessage());
        }
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\BloqueoManager.java -----

package com.banco.microservicios;

import java.util.HashSet;
import java.util.Set;

public class BloqueoManager {
    private static final Set<String> cuentasBloqueadas = new HashSet<>();

    // Método sincronizado para obtener acceso
    public static synchronized boolean obtenerAcceso(String cuenta) {
        if (cuentasBloqueadas.contains(cuenta)) {
            return false; // Ya está en uso
        } else {
            cuentasBloqueadas.add(cuenta);
            return true;
        }
    }

    // Método sincronizado para liberar el acceso
    public static synchronized void liberarAcceso(String cuenta) {
        cuentasBloqueadas.remove(cuenta);
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\ConcurrencyService.java -----

package com.banco.microservicios;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class ConcurrencyService {
    public static void main(String[] args) {
        try {
            // Crear servidor HTTP en el puerto 8084
            HttpServer server = HttpServer.create(new InetSocketAddress(8084), 0);

            // Rutas
            server.createContext("/acceso", new AccesoHandler(true));
            server.createContext("/liberar", new AccesoHandler(false));

            server.setExecutor(null); // Usa el executor por defecto
            server.start();

            System.out.println("ConcurrencyService iniciado en http://localhost:8084");

        } catch (Exception e) {
            System.out.println("Error al iniciar ConcurrencyService: " + e.getMessage());
        }
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\CuentaBloqueoDTO.java -----

package com.banco.microservicios;

public class CuentaBloqueoDTO {
    private String cuenta;

    public CuentaBloqueoDTO() {}

    public CuentaBloqueoDTO(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\Login.java -----

package com.banco.microservicios;

public class Login {
    private String numero;
    private int nip;

    public Login() {}

    // Getters y Setters
    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public int getNip() {
        return nip;
    }

    public void setNip(int nip) {
        this.nip = nip;
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\LoginHandler.java -----

package com.banco.microservicios;

import com.google.gson.Gson;
import com.sun.net.httpserver.*;

import java.io.*;

public class LoginHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "POST, OPTIONS");
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1); // Sin contenido
            return;
        }
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(405, -1); // Método no permitido
            return;
        }
        InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
        BufferedReader br = new BufferedReader(isr);
        StringBuilder jsonBuilder = new StringBuilder();
        String linea;
        while ((linea = br.readLine()) != null) {
            jsonBuilder.append(linea);
        }
        Gson gson = new Gson();
        Login login = gson.fromJson(jsonBuilder.toString(), Login.class);
        boolean valido = BaseDatos.validarCuenta(login.getNumero(), login.getNip());
        String respuesta = valido ? "Autenticacion Exitosa" : "Error en autenticación";
        int codigo = valido ? 200 : 401;
        exchange.sendResponseHeaders(codigo, respuesta.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(respuesta.getBytes());
        os.close();
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\LoginService.java -----

package com.banco.microservicios;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class LoginService {
    public static void main(String[] args) {
        try {
            // Crear el servidor en puerto 8081
            HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);

            // Asociar la ruta /login con el manejador
            server.createContext("/login", new LoginHandler());

            // Empezar el servidor
            server.setExecutor(null); // Usa el executor por defecto
            server.start();

            System.out.println("Servidor de autenticación iniciado en http://localhost:8081/login");
        } catch (Exception e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }
}




// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\OperacionDTO.java -----

package com.banco.microservicios;

public class OperacionDTO {
    private String cuenta;
    private double monto;

    // Constructor vacío (necesario para Gson)
    public OperacionDTO() {}

    // Constructor útil para enviar solicitudes internas
    public OperacionDTO(String cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\OperacionHandler.java -----

package com.banco.microservicios;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class OperacionHandler implements HttpHandler {
    private final String tipoOperacion;
    private final Gson gson = new Gson();

    public OperacionHandler(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "POST, OPTIONS");

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1); // No Content
            return;
        }

        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(405, -1); // Método no permitido
            return;
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(exchange.getRequestBody()));
        StringBuilder body = new StringBuilder();
        String linea;
        while ((linea = br.readLine()) != null) {
            body.append(linea);
        }

        if (tipoOperacion.equals("transferencia")) {
            TransferenciaDTO dto = gson.fromJson(body.toString(), TransferenciaDTO.class);
            procesarTransferencia(exchange, dto);
        } else {
            OperacionDTO dto = gson.fromJson(body.toString(), OperacionDTO.class);
            if (tipoOperacion.equals("deposito")) {
                procesarDeposito(exchange, dto);
            } else if (tipoOperacion.equals("retiro")) {
                procesarRetiro(exchange, dto);
            }
        }
    }


    private void procesarDeposito(HttpExchange exchange, OperacionDTO dto) throws IOException {
        System.out.println(">> Cuenta: " + dto.getCuenta());
        System.out.println(">> Monto recibido: " + dto.getMonto());

        
        double saldoActual = consultarSaldo(dto.getCuenta());
        if (saldoActual < 0) {
            enviarRespuesta(exchange, 404, "Cuenta no encontrada");
            return;
        }

        double nuevoSaldo = saldoActual + dto.getMonto();
        if (actualizarSaldo(dto.getCuenta(), nuevoSaldo)) {
            BaseDatos.registrarMovimiento(dto.getCuenta(), "deposito", dto.getMonto());
            enviarRespuesta(exchange, 200, "Depósito exitoso. Nuevo saldo: $" + nuevoSaldo);
        } else {
            enviarRespuesta(exchange, 500, "Error al actualizar saldo");
        }
    }

    private void procesarRetiro(HttpExchange exchange, OperacionDTO dto) throws IOException {
        if (!solicitarAcceso(dto.getCuenta())) {
            enviarRespuesta(exchange, 423, "La cuenta está en uso. Intente más tarde.");
            return;
        }

        try {
            double saldoActual = consultarSaldo(dto.getCuenta());
            if (saldoActual < 0) {
                enviarRespuesta(exchange, 404, "Cuenta no encontrada");
                return;
            }

            if (dto.getMonto() > saldoActual) {
                enviarRespuesta(exchange, 400, "Saldo insuficiente");
                return;
            }

            double nuevoSaldo = saldoActual - dto.getMonto();
            if (actualizarSaldo(dto.getCuenta(), nuevoSaldo)) {
                BaseDatos.registrarMovimiento(dto.getCuenta(), "retiro", dto.getMonto());
                enviarRespuesta(exchange, 200, "Retiro exitoso. Nuevo saldo: $" + nuevoSaldo);
            } else {
                enviarRespuesta(exchange, 500, "Error al actualizar saldo");
            }
        } finally {
            liberarAcceso(dto.getCuenta());
        }
    }


    private void procesarTransferencia(HttpExchange exchange, TransferenciaDTO dto) throws IOException {
        boolean origenOk = false;
        boolean destinoOk = false;
        try {
            if (!solicitarAcceso(dto.getCuentaOrigen())) {
                enviarRespuesta(exchange, 423, "Cuenta origen en uso. Intente más tarde.");
                return;
            }
            origenOk = true;
            if (!solicitarAcceso(dto.getCuentaDestino())) {
                enviarRespuesta(exchange, 423, "Cuenta destino en uso. Intente más tarde.");
                return;
            }
            destinoOk = true;
            double saldoOrigen = consultarSaldo(dto.getCuentaOrigen());
            double saldoDestino = consultarSaldo(dto.getCuentaDestino());
            if (saldoOrigen < 0 || saldoDestino < 0) {
                enviarRespuesta(exchange, 404, "Cuenta origen o destino no encontrada");
                return;
            }
            if (dto.getMonto() <= 0 || dto.getMonto() > saldoOrigen) {
                enviarRespuesta(exchange, 400, "Saldo insuficiente o monto inválido");
                return;
            }
            double nuevoOrigen = saldoOrigen - dto.getMonto();
            double nuevoDestino = saldoDestino + dto.getMonto();
            if (actualizarSaldo(dto.getCuentaOrigen(), nuevoOrigen) &&
                actualizarSaldo(dto.getCuentaDestino(), nuevoDestino)) {

                BaseDatos.registrarMovimiento(dto.getCuentaOrigen(), "transferencia", dto.getMonto());
                BaseDatos.registrarTransferencia(dto.getCuentaOrigen(), dto.getCuentaDestino(), dto.getMonto());

                enviarRespuesta(exchange, 200, "Transferencia exitosa");
            } else {
                enviarRespuesta(exchange, 500, "Error al actualizar los saldos");
            }
        } finally {
            if (destinoOk) liberarAcceso(dto.getCuentaDestino());
            if (origenOk) liberarAcceso(dto.getCuentaOrigen());
        }
    }



    private double consultarSaldo(String cuenta) {
        try {
            URL url = new URL("http://localhost:8082/saldo?cuenta=" + cuenta);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            if (conn.getResponseCode() == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                return Double.parseDouble(in.readLine());
            }
        } catch (Exception e) {
            System.out.println("Error al consultar saldo: " + e.getMessage());
        }
        return -1;
    }

    private boolean actualizarSaldo(String cuenta, double nuevoSaldo) {
        try {
            URL url = new URL("http://localhost:8082/saldo/actualizar");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String json = gson.toJson(new ActualizarSaldoDTO(cuenta, nuevoSaldo));
            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            System.out.println(">> Actualizando saldo en cuenta: " + cuenta);
            System.out.println(">> Nuevo saldo en BD: " + nuevoSaldo);
            System.out.println(">> Código de respuesta: " + conn.getResponseCode());

            return conn.getResponseCode() == 200;

        } catch (Exception e) {
            System.out.println("Error al actualizar saldo: " + e.getMessage());
            return false;
        }
    }


    private void enviarRespuesta(HttpExchange exchange, int codigo, String mensaje) throws IOException {
        byte[] respuesta = mensaje.getBytes();
        exchange.sendResponseHeaders(codigo, respuesta.length);
        OutputStream os = exchange.getResponseBody();
        os.write(respuesta);
        os.close();
    }
    
    private boolean solicitarAcceso(String cuenta) {
        System.out.println("⚠️ LLAMANDO A solicitarAcceso PARA: " + cuenta);

        try {
            for (int i = 0; i < 3; i++) {
                URL url = new URL("http://localhost:8084/acceso");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setDoOutput(true);

                String json = gson.toJson(new OperacionDTO(cuenta, 0)); // solo usamos el campo cuenta
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(json.getBytes());
                    os.flush();
                }

                int code = conn.getResponseCode();
                if (code == 200) {
                    return true;
                }

                Thread.sleep(500); // espera antes de reintentar
            }
        } catch (Exception e) {
            System.out.println("Error al solicitar acceso de concurrencia: " + e.getMessage());
        }
        return false;
    }

    private void liberarAcceso(String cuenta) {
        System.out.println("⚠️ LLAMANDO A liberarAcceso PARA: " + cuenta);

        try {
            URL url = new URL("http://localhost:8084/liberar");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String json = gson.toJson(new OperacionDTO(cuenta, 0));
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            System.out.println(">> Se envió liberación para cuenta: " + cuenta);
            System.out.println(">> Código respuesta liberar: " + conn.getResponseCode());

        } catch (Exception e) {
            System.out.println("❌ Error al liberar acceso de concurrencia: " + e.getMessage());
        }
    }

}


    




// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\SaldoHandler.java -----

package com.banco.microservicios;

import com.google.gson.Gson;
import com.sun.net.httpserver.*;

import java.io.*;
import java.net.URI;

public class SaldoHandler implements HttpHandler {
    private final Gson gson = new Gson();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");

        String metodo = exchange.getRequestMethod();

        if ("OPTIONS".equalsIgnoreCase(metodo)) {
            exchange.sendResponseHeaders(204, -1); // No Content
            return;
        }

        if ("GET".equalsIgnoreCase(metodo)) {
            manejarConsultaSaldo(exchange);
        } else if ("POST".equalsIgnoreCase(metodo)) {
            manejarActualizacionSaldo(exchange);
        } else {
            exchange.sendResponseHeaders(405, -1); // Método no permitido
        }
    }

    private void manejarConsultaSaldo(HttpExchange exchange) throws IOException {
        URI uri = exchange.getRequestURI();
        String query = uri.getQuery(); // Ej: "cuenta=1234567890"

        String cuenta = null;
        if (query != null && query.startsWith("cuenta=")) {
            cuenta = query.substring("cuenta=".length());
        }

        String respuesta;
        int codigo;
        if (cuenta != null) {
            double saldo = BaseDatos.consultarSaldo(cuenta);
            if (saldo >= 0) {
                respuesta = String.valueOf(saldo);
                codigo = 200;
            } else {
                respuesta = "Cuenta no encontrada";
                codigo = 404;
            }
        } else {
            respuesta = "Parámetro 'cuenta' faltante";
            codigo = 400;
        }

        enviarRespuesta(exchange, codigo, respuesta);
    }

    private void manejarActualizacionSaldo(HttpExchange exchange) throws IOException {
        InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
        BufferedReader br = new BufferedReader(isr);
        StringBuilder json = new StringBuilder();
        String linea;
        while ((linea = br.readLine()) != null) {
            json.append(linea);
        }

        ActualizarSaldoDTO datos = gson.fromJson(json.toString(), ActualizarSaldoDTO.class);

        boolean actualizado = BaseDatos.actualizarSaldo(datos.getCuenta(), datos.getNuevoSaldo());
        String respuesta = actualizado ? "Saldo actualizado correctamente" : "Error: cuenta no encontrada";
        int codigo = actualizado ? 200 : 404;

        enviarRespuesta(exchange, codigo, respuesta);
    }

    private void enviarRespuesta(HttpExchange exchange, int codigo, String mensaje) throws IOException {
        byte[] resp = mensaje.getBytes();
        exchange.sendResponseHeaders(codigo, resp.length);
        OutputStream os = exchange.getResponseBody();
        os.write(resp);
        os.close();
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\TransactionService.java -----

package com.banco.microservicios;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class TransactionService {
    public static void main(String[] args) {
        try {
            // Puerto del microservicio de transacciones
            HttpServer server = HttpServer.create(new InetSocketAddress(8083), 0);

            // Asociar rutas a su manejador
            server.createContext("/deposito", new OperacionHandler("deposito"));
            server.createContext("/retiro", new OperacionHandler("retiro"));
            server.createContext("/transferencia", new OperacionHandler("transferencia"));

            server.setExecutor(null); // Executor por defecto
            server.start();

            System.out.println("TransactionService iniciado en http://localhost:8083");

        } catch (Exception e) {
            System.out.println("Error al iniciar TransactionService: " + e.getMessage());
        }
    }
}



// ----- ARCHIVO: D:\ESCOM\8vo\Gómez Galván Diego Yael - 2022630458-20251014T042649Z-1-001\Gómez Galván Diego Yael - 2022630458\Practica 7 - Microservicios\Microservicios\Microservicios\src\main\java\com\banco\microservicios\TransferenciaDTO.java -----

package com.banco.microservicios;

public class TransferenciaDTO {
    private String cuentaOrigen;
    private String cuentaDestino;
    private double monto;

    // Constructor vacío necesario para Gson
    public TransferenciaDTO() {}

    // Constructor útil (opcional)
    public TransferenciaDTO(String cuentaOrigen, String cuentaDestino, double monto) {
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
    }

    public String getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(String cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}



