package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.boundary.jsf;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control.ProductoDAO;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Producto;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@ViewScoped
public class ProductoFrm implements Serializable {

    @Inject
    private ProductoDAO productoDAO;

    private List<Producto> productos;
    private Producto seleccionado;
    private boolean nuevo = false;

    // Interfaz esperada por las páginas
    private String estado = "NADA"; // NADA, MODIFICAR, CREAR
    private int pageSize = 10;

    @PostConstruct
    public void init() {
        cargarProductos();
    }

    public void cargarProductos() {
        try {
            productos = productoDAO.findAll();
            if (seleccionado == null) seleccionado = new Producto();
        } catch (Exception e) {
            Logger.getLogger(ProductoFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al cargar productos", e.getMessage()));
            productos = java.util.Collections.emptyList();
        }
    }

    public void nuevo() {
        seleccionado = new Producto();
        nuevo = true;
        estado = "CREAR";
    }

    public void editar(Producto p) {
        seleccionado = p;
        nuevo = false;
        estado = "MODIFICAR";
    }

    public void guardar() {
        try {
            if (seleccionado == null) return;
            if (nuevo) {
                Producto creado = productoDAO.create(seleccionado);
                if (creado != null) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Producto creado"));
                } else {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo crear el producto"));
                }
            } else {
                Producto actualizado = productoDAO.update(seleccionado);
                if (actualizado != null) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Producto actualizado"));
                } else {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo actualizar el producto"));
                }
            }
            cargarProductos();
            seleccionado = null;
            nuevo = false;
            estado = "NADA";
        } catch (Exception e) {
            Logger.getLogger(ProductoFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    public void eliminar(Producto p) {
        try {
            if (p == null || p.getId() == null) return;
            boolean ok = productoDAO.delete(p.getId());
            if (ok) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Producto eliminado"));
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo eliminar el producto"));
            }
            cargarProductos();
        } catch (Exception e) {
            Logger.getLogger(ProductoFrm.class.getName()).log(Level.SEVERE, e.getMessage(), e);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    // Métodos/propiedades esperadas por las páginas
    public List<Producto> getModelo() {
        return productos;
    }

    public Producto getRegistro() {
        return seleccionado;
    }

    public void setRegistro(Producto registro) {
        this.seleccionado = registro;
    }

    public String getEstado() {
        return estado;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void seleccionarRegistro(Object event) {
        estado = "MODIFICAR";
    }

    public void cancelar() {
        seleccionado = null;
        nuevo = false;
        estado = "NADA";
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public Producto getSeleccionado() {
        return seleccionado;
    }

    public void setSeleccionado(Producto seleccionado) {
        this.seleccionado = seleccionado;
    }

    public boolean isNuevo() {
        return nuevo;
    }

}
