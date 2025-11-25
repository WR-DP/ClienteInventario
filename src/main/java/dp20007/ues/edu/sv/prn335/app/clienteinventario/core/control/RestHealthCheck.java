package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class RestHealthCheck {
    public static void main(String[] args) {
        String url = RestConfig.resourceUrl("tipoProducto");
        System.out.println("Probando conexión al endpoint: " + url);
        Client client = ClientBuilder.newClient();
        try {
            WebTarget target = client.target(url);
            try (Response response = target.request(MediaType.APPLICATION_JSON).get()) {
                System.out.println("HTTP status: " + response.getStatus());
                String body = "";
                try {
                    body = response.readEntity(String.class);
                } catch (Exception ex) {
                    System.err.println("No se pudo leer el cuerpo como texto: " + ex.getMessage());
                }
                if (response.getStatus() == 200) {
                    System.out.println("Cuerpo (primeros 2000 chars):\n" + (body.length() > 2000 ? body.substring(0,2000) + "..." : body));
                } else if (response.getStatus() == 204) {
                    System.out.println("No content (204) — recurso vacío");
                } else {
                    System.out.println("Respuesta inesperada: status=" + response.getStatus() + " body=" + body);
                }
            }
        } catch (Exception e) {
            System.err.println("Error conectando al servicio: " + e.getMessage());
            e.printStackTrace();
            System.exit(2);
        } finally {
            client.close();
        }
        System.out.println("Health check finalizado.");
    }
}
