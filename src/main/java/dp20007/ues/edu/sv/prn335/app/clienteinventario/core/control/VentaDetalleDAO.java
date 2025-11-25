package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.boundary.jsf.VentaFrm;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.VentaDetalle;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
@LocalBean
public class VentaDetalleDAO extends InventarioDefaultDataAccess<VentaDetalle, Object> implements Serializable {
    @PersistenceContext(unitName = "InventarioPU")
    private EntityManager em;

    public VentaDetalleDAO() {
        super(VentaDetalle.class);
    }

    @Override
    public EntityManager getEntityManager() {
        return em;
    }

    @Override
    protected Class<VentaDetalle> getEntityClass() {
        return VentaDetalle.class;
    }

    //buscar por idVenta<---------------------------------------------------------------------------------------------------------
    public List<VentaDetalle> findByIdVenta(UUID idVenta, int first, int max) {
        if (idVenta != null) {
            try {
                TypedQuery<VentaDetalle> q = em.createNamedQuery("VentaDetalle.findByIdVenta", VentaDetalle.class);
                q.setParameter("idVenta", idVenta);
                q.setFirstResult(first);
                q.setMaxResults(max);
                return q.getResultList();
            } catch (Exception ex) {
                throw new IllegalStateException("Parametro no valido", ex);
            }
        }
        return List.of();
    }

    //contar por idVenta<---------------------------------------------------------------------------------------------------------
    public int countByIdVenta(UUID idVenta) {
        if (idVenta != null) {
            try {
                TypedQuery<Long> q = em.createNamedQuery("VentaDetalle.countByIdVenta", Long.class);
                q.setParameter("idVenta", idVenta);
                return ((Long) q.getSingleResult()).intValue();
            } catch (Exception ex) {
                throw new IllegalStateException("Parametro no valido", ex);
            }
        }
        return 0;
    }

    public BigDecimal calcularMontoTotal(List<sv.edu.ues.occ.ingenieria.prn335.inventario.web.core.entity.VentaDetalle> detalles) {
        BigDecimal total = BigDecimal.ZERO;
        if (detalles == null || detalles.isEmpty()) return total;
        try {
            for (sv.edu.ues.occ.ingenieria.prn335.inventario.web.core.entity.VentaDetalle d : detalles) {
                BigDecimal cantidadBd = BigDecimal.ZERO;
                try {
                    Object c = d.getCantidad();
                    if (c instanceof Number) {
                        cantidadBd = BigDecimal.valueOf(((Number) c).doubleValue());
                    } else {
                        cantidadBd = new BigDecimal(c == null ? "0" : c.toString());
                    }
                } catch (Exception ex) {
                    cantidadBd = BigDecimal.ZERO;
                }

                BigDecimal precioBd = BigDecimal.ZERO;
                try {
                    Object p = d.getPrecio();
                    if (p instanceof BigDecimal) {
                        precioBd = (BigDecimal) p;
                    } else if (p instanceof Number) {
                        precioBd = BigDecimal.valueOf(((Number) p).doubleValue());
                    } else if (p != null) {
                        precioBd = new BigDecimal(p.toString());
                    }
                } catch (Exception ex) {
                    precioBd = BigDecimal.ZERO;
                }

                total = total.add(precioBd.multiply(cantidadBd));
            }
        } catch (Exception ex) {
            Logger.getLogger(VentaFrm.class.getName()).log(Level.SEVERE, ex.getMessage(), ex);
        }
        return total;
    }




}