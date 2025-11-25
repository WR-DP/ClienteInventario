package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.KardexDetalle;

import java.io.Serializable;

@Stateless
@LocalBean
public class KardexDetalleDAO extends InventarioDefaultDataAccess<KardexDetalle, Object> implements Serializable {
    @PersistenceContext(unitName = "InventarioPU")
    private EntityManager em;

    public KardexDetalleDAO() {
        super(KardexDetalle.class);
    }

    @Override
    public EntityManager getEntityManager() {
        return em;
    }

    @Override
    protected Class<KardexDetalle> getEntityClass() {
        return KardexDetalle.class;
    }

}
