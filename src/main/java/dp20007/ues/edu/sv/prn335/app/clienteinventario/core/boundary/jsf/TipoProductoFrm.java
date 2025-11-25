package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.boundary.jsf;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control.TipoProductoDAO;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.TipoProducto;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named("tipoProductoFrm")
@ViewScoped
public class TipoProductoFrm implements Serializable {

    @Inject
    private TipoProductoDAO tipoProductoDAO;

    private List<TipoProducto> tipos;
    private TipoProducto seleccionado;
    private boolean nuevo = false;

    @PostConstruct
    public void init() {
        cargarTipos();
    }

    public void cargarTipos() {
        try {
            tipos = tipoProductoDAO.findAll();
        } catch (Exception e) {
            Logger.getLogger(TipoProductoFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al cargar tipos", e.getMessage()));
            tipos = java.util.Collections.emptyList();
        }
    }

    public void nuevo() {
        seleccionado = new TipoProducto();
        nuevo = true;
    }

    public void editar(TipoProducto t) {
        seleccionado = t;
        nuevo = false;
    }

    public void guardar() {
        try {
            if (seleccionado == null) return;
            if (nuevo) {
                TipoProducto creado = tipoProductoDAO.create(seleccionado);
                if (creado != null) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Tipo creado"));
                } else {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo crear el tipo"));
                }
            } else {
                TipoProducto actualizado = tipoProductoDAO.update(seleccionado);
                if (actualizado != null) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Tipo actualizado"));
                } else {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo actualizar el tipo"));
                }
            }
            cargarTipos();
            seleccionado = null;
            nuevo = false;
        } catch (Exception e) {
            Logger.getLogger(TipoProductoFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    public void eliminar(TipoProducto t) {
        try {
            if (t == null || t.getId() == null) return;
            boolean ok = tipoProductoDAO.delete(t.getId());
            if (ok) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Tipo eliminado"));
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo eliminar el tipo"));
            }
            cargarTipos();
        } catch (Exception e) {
            Logger.getLogger(TipoProductoFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    public List<TipoProducto> getTipos() {
        return tipos;
    }

    public TipoProducto getSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(TipoProducto seleccionado) {
        this.seleccionado = seleccionado;
    }

    public boolean isNuevo() {
        return nuevo;
    }

}
