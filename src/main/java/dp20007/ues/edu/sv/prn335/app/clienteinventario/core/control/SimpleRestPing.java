// ...existing code...
package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class SimpleRestPing {
    public static void main(String[] args) {
        String endpoint = RestConfig.resourceUrl("tipoProducto");
        System.out.println("Ping GET -> " + endpoint);
        HttpURLConnection conn = null;
        try {
            URL url = new URL(endpoint);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int status = conn.getResponseCode();
            System.out.println("HTTP status: " + status);
            BufferedReader in;
            if (status >= 200 && status < 400) {
                in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            } else {
                in = new BufferedReader(new InputStreamReader(conn.getErrorStream() == null ? conn.getInputStream() : conn.getErrorStream()));
            }
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line).append('\n');
            }
            in.close();
            String body = sb.toString();
            System.out.println("Body (first 2000 chars):\n" + (body.length() > 2000 ? body.substring(0,2000) + "..." : body));
        } catch (Exception e) {
            System.err.println("Error pinging endpoint: " + e.getMessage());
            e.printStackTrace();
            System.exit(2);
        } finally {
            if (conn != null) conn.disconnect();
        }
        System.out.println("SimpleRestPing finished.");
    }
}

