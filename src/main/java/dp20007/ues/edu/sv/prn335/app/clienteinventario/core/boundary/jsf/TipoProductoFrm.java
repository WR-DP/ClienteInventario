package dp20007.ues.edu.sv.prn335.app.clienteinventario.core.boundary.jsf;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.NodeSelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.control.TipoProductoDAO;
import dp20007.ues.edu.sv.prn335.app.clienteinventario.core.entity.TipoProducto;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Named("tipoProductoFrm")
@ViewScoped
public class TipoProductoFrm implements Serializable {

}
