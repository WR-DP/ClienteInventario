// java
package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.TipoProducto;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
@LocalBean
public class TipoProductoDAO implements Serializable {

    private static final long serialVersionUID = 1L;

    Client client;
    WebTarget target;

    public TipoProductoDAO() {
        client = ClientBuilder.newClient();
        // el servicio remoto expone `tipoProducto` (camelCase)
        target = client.target(RestConfig.resourceUrl("tipoProducto"));
    }

    public List<TipoProducto> findRange(int first, int max) throws IllegalArgumentException {
        WebTarget t = target.queryParam("first", first).queryParam("max", max);
        try (Response response = t.request(MediaType.APPLICATION_JSON).get()) {
            if(response.getStatus() == 200) {
                List<TipoProducto> salida = response.readEntity(new GenericType<List<TipoProducto>>() {});
                return salida;
            } else if (response.getStatus() == 204) {
                return java.util.Collections.emptyList();
            }
        } catch (Exception e) {
            Logger.getLogger(TipoProductoDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        throw new IllegalArgumentException("No se puede accedere al repositorio");
    }

    public List<TipoProducto> findAll() {
        try (Response response = target.request(MediaType.APPLICATION_JSON).get()) {
            if (response.getStatus() == 200) {
                return response.readEntity(new GenericType<List<TipoProducto>>() {});
            }
        } catch (Exception e) {
            Logger.getLogger(TipoProductoDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return java.util.Collections.emptyList();
    }

    public TipoProducto findById(Long id) {
        try (Response response = target.path(String.valueOf(id)).request(MediaType.APPLICATION_JSON).get()) {
            if (response.getStatus() == 200) {
                return response.readEntity(TipoProducto.class);
            }
        } catch (Exception e) {
            Logger.getLogger(TipoProductoDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return null;
    }

    public TipoProducto create(TipoProducto entidad) {
        try (Response response = target.request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(entidad, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() == 201 || response.getStatus() == 200) {
                return response.readEntity(TipoProducto.class);
            }
        } catch (Exception e) {
            Logger.getLogger(TipoProductoDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return null;
    }

    public TipoProducto update(TipoProducto entidad) {
        if (entidad == null || entidad.getId() == null) return null;
        try (Response response = target.path(String.valueOf(entidad.getId()))
                .request(MediaType.APPLICATION_JSON)
                .put(Entity.entity(entidad, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() == 200) {
                return response.readEntity(TipoProducto.class);
            }
        } catch (Exception e) {
            Logger.getLogger(TipoProductoDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return null;
    }

    public boolean delete(Long id) {
        try (Response response = target.path(String.valueOf(id)).request().delete()) {
            return response.getStatus() == 200 || response.getStatus() == 204;
        } catch (Exception e) {
            Logger.getLogger(TipoProductoDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return false;
    }
}
