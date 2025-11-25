package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Kardex;

import java.io.Serializable;

@Stateless
@LocalBean
public class KardexDAO extends InventarioDefaultDataAccess<Kardex, Object> implements Serializable {
    @PersistenceContext(unitName = "InventarioPU")
    private EntityManager em;

    public KardexDAO() {
        super(Kardex.class);
    }


    @Override
    public EntityManager getEntityManager() {
        return em;
    }

    @Override
    protected Class<Kardex> getEntityClass() {
        return Kardex.class;
    }

}
