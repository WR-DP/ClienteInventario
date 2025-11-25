package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.boundary.jsf;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control.ClienteDAO;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Cliente;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named("clienteFrm")
@ViewScoped
public class ClienteFrm implements Serializable {

    @Inject
    private ClienteDAO clienteDAO;

    private List<Cliente> clientes;
    private Cliente seleccionado;
    private boolean nuevo = false;

    // Interfaz esperada por las páginas
    private String estado = "NADA"; // NADA, MODIFICAR, CREAR
    private int pageSize = 10;

    @PostConstruct
    public void init() {
        cargarClientes();
    }

    public void cargarClientes() {
        try {
            clientes = clienteDAO.findAll();
            // garantizar que registro está inicializado
            if (seleccionado == null) seleccionado = new Cliente();
        } catch (Exception e) {
            Logger.getLogger(ClienteFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al cargar clientes", e.getMessage()));
            clientes = java.util.Collections.emptyList();
        }
    }

    public void nuevo() {
        seleccionado = new Cliente();
        nuevo = true;
        estado = "CREAR";
    }

    public void editar(Cliente c) {
        seleccionado = c;
        nuevo = false;
        estado = "MODIFICAR";
    }

    public void guardar() {
        try {
            if (seleccionado == null) return;
            if (nuevo) {
                Cliente creado = clienteDAO.create(seleccionado);
                if (creado != null) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente creado"));
                } else {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo crear el cliente"));
                }
            } else {
                Cliente actualizado = clienteDAO.update(seleccionado);
                if (actualizado != null) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente actualizado"));
                } else {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo actualizar el cliente"));
                }
            }
            // volver al estado de lista
            cargarClientes();
            seleccionado = null;
            nuevo = false;
            estado = "NADA";
        } catch (Exception e) {
            Logger.getLogger(ClienteFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    public void eliminar(Cliente c) {
        try {
            if (c == null || c.getId() == null) return;
            boolean ok = clienteDAO.delete(c.getId());
            if (ok) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente eliminado"));
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo eliminar el cliente"));
            }
            cargarClientes();
        } catch (Exception e) {
            Logger.getLogger(ClienteFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    // Nuevos métodos/personalizaciones para las páginas existentes
    public List<Cliente> getModelo() {
        return clientes;
    }

    public Cliente getRegistro() {
        return seleccionado;
    }

    public void setRegistro(Cliente registro) {
        this.seleccionado = registro;
    }

    public String getEstado() {
        return estado;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void selectionHandler(Object event) {
        // Simplemente cambia el estado a modificar cuando hay selección
        estado = "MODIFICAR";
    }

    public void cancelar() {
        seleccionado = null;
        nuevo = false;
        estado = "NADA";
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public Cliente getSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(Cliente seleccionado) {
        this.seleccionado = seleccionado;
    }

    public boolean isNuevo() {
        return nuevo;
    }

}
