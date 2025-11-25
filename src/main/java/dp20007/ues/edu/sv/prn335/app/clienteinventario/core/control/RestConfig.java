// ...existing code...
package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

/**
 * Configuración central para la base URL del servicio REST remoto.
 * Lee primero la variable de entorno INVENTARIO_BASE_URL, luego la propiedad del sistema inventario.base.url
 * y si ninguna existe, usa el valor por defecto.
 */
public final class RestConfig {
    private static final String ENV_NAME = "INVENTARIO_BASE_URL";
    private static final String SYS_PROP = "inventario.base.url";
    private static final String DEFAULT = "http://localhost:9080/InventarioWebAppPrn335/resources/v1";

    private RestConfig() {}

    public static String getBaseUrl() {
        String v = System.getenv(ENV_NAME);
        if (v != null && !v.isBlank()) return v;
        v = System.getProperty(SYS_PROP);
        if (v != null && !v.isBlank()) return v;
        return DEFAULT;
    }

    public static String resourceUrl(String resourcePath) {
        String base = getBaseUrl();
        if (base.endsWith("/")) base = base.substring(0, base.length()-1);
        if (!resourcePath.startsWith("/")) resourcePath = "/" + resourcePath;
        return base + resourcePath;
    }
}
// ...existing code...
