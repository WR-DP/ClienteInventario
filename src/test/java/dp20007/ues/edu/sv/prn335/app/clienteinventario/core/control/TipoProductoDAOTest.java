package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control;

import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.TipoProducto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TipoProductoDAOTest {

    @Test
    public void findRangeTest(){
        TipoProductoDAO dao = new TipoProductoDAO();
        int first = 0;
        int max = 10;
        try {
            var resultado = dao.findRange(first,max);
            assertNotNull(resultado);
            assertTrue(resultado.size() >=0);
            for(TipoProducto tipoProducto : resultado){
                System.out.println("TipoProducto ID: " + tipoProducto.getId() + ", Nombre: " + tipoProducto.getNombre());
            }
        } catch (IllegalArgumentException e) {
            fail("No se pudo acceder al repositorio: " + e.getMessage());
        }
    }

}