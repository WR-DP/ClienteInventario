package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Compra;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Proveedor;

import java.io.Serializable;

@Stateless
@LocalBean
public class CompraDAO extends InventarioDefaultDataAccess<Compra, Object> implements Serializable {

    @PersistenceContext(unitName = "InventarioPU")
    private EntityManager em;

    public CompraDAO() {
        super(Compra.class);
    }

    @Override
    public EntityManager getEntityManager() {
        return em;
    }

    @Override
    protected Class<Compra> getEntityClass() {
        return Compra.class;
    }

    @Override
    public int count() throws IllegalStateException {
        return super.count();
    }

    public Object contarLibrosParaRecepcion() {
        return null;
    }

    public Proveedor findProveedorById(Integer id){
        return em.find(Proveedor.class, id);
    }
}
