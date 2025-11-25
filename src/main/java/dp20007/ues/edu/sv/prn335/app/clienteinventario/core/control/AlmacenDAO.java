package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.Almacen;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.TipoAlmacen;

import java.io.Serializable;

@Stateless
@LocalBean
public class AlmacenDAO extends InventarioDefaultDataAccess<Almacen, Object> implements Serializable {
    @PersistenceContext(unitName = "InventarioPU")
    private EntityManager em;

    public AlmacenDAO() {
        super(Almacen.class);
    }

    @Override
    public EntityManager getEntityManager() {
        return em;
    }

    @Override
    protected Class<Almacen> getEntityClass() {
        return Almacen.class;
    }

    @Override
    public int count() throws IllegalStateException {
        return super.count();
    }
    public TipoAlmacen findTipoAlmacenById(Integer id){
        return em.find(TipoAlmacen.class, id);
    }


}

