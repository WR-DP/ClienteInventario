package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Cliente;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
@LocalBean
public class ClienteDAO implements Serializable {

    private Client client;
    private WebTarget target;

    public ClienteDAO() {
        client = ClientBuilder.newClient();
        target = client.target(RestConfig.resourceUrl("cliente"));
    }

    public List<Cliente> findAll() {
        try (Response response = target.request(MediaType.APPLICATION_JSON).get()) {
            if (response.getStatus() == 200) {
                return response.readEntity(new GenericType<List<Cliente>>() {});
            }
        } catch (Exception e) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return java.util.Collections.emptyList();
    }

    public Cliente findById(UUID id) {
        try (Response response = target.path(String.valueOf(id)).request(MediaType.APPLICATION_JSON).get()) {
            if (response.getStatus() == 200) {
                return response.readEntity(Cliente.class);
            }
        } catch (Exception e) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return null;
    }

    public Cliente create(Cliente cliente) {
        try (Response response = target.request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(cliente, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() == 201 || response.getStatus() == 200) {
                return response.readEntity(Cliente.class);
            }
        } catch (Exception e) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return null;
    }

    public Cliente update(Cliente cliente) {
        if (cliente == null || cliente.getId() == null) return null;
        try (Response response = target.path(String.valueOf(cliente.getId()))
                .request(MediaType.APPLICATION_JSON)
                .put(Entity.entity(cliente, MediaType.APPLICATION_JSON))) {
            if (response.getStatus() == 200) {
                return response.readEntity(Cliente.class);
            }
        } catch (Exception e) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return null;
    }

    public boolean delete(UUID id) {
        try (Response response = target.path(String.valueOf(id)).request().delete()) {
            return response.getStatus() == 200 || response.getStatus() == 204;
        } catch (Exception e) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, e.getMessage(), e);
        }
        return false;
    }

}