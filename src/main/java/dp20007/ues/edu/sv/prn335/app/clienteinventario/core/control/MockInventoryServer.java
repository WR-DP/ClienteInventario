// ...existing code...
package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class MockInventoryServer {
    public static void main(String[] args) throws Exception {
        int port = 9080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/InventarioWebAppPrn335/resources/v1/tipoProducto", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                String json = "[{" +
                        "\"activo\":true,\"comentarios\":\"Productos alimenticios\",\"id\":1,\"nombre\":\"Alimentos y Bebidas\"}," +
                        "{\"activo\":true,\"comentarios\":\"Productos electronicos\",\"id\":2,\"nombre\":\"Electronicos\"}]";
                byte[] bytes = json.getBytes("UTF-8");
                exchange.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
                exchange.sendResponseHeaders(200, bytes.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(bytes);
                }
            }
        });
        server.setExecutor(null);
        server.start();
        System.out.println("MockInventoryServer started on port " + port);
        // keep running
        Object lock = new Object();
        synchronized(lock) { lock.wait(); }
    }
}

