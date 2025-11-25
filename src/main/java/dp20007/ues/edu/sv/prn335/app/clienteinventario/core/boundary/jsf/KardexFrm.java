package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.boundary.jsf;

import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control.InventarioDAOInterface;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control.InventarioDefaultDataAccess;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Kardex;

import java.io.Serializable;

@Named
@ViewScoped
public class KardexFrm extends DefaultFrm<Kardex> implements Serializable {
    @Override
    protected FacesContext getFacesContext() {
        return null;
    }

    @Override
    protected InventarioDAOInterface<Kardex, Object> getDao() {
        return null;
    }

    @Override
    protected String getIdAsText(Kardex r) {
        return "";
    }

    @Override
    protected Kardex getIdByText(String id) {
        return null;
    }

    @Override
    protected Kardex nuevoRegistro() {
        return null;
    }

    @Override
    public InventarioDefaultDataAccess getDataAccess() {
        return null;
    }

    @Override
    protected Kardex buscarRegistroPorId(Object id) {
        return null;
    }
}
