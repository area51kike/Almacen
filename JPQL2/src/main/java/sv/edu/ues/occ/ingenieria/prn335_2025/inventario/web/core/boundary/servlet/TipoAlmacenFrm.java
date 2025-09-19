package sv.edu.ues.occ.ingenieria.prn335_2025.inventario.web.core.boundary.servlet;

import jakarta.annotation.PostConstruct;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import sv.edu.ues.occ.ingenieria.prn335_2025.inventario.web.core.control.TipoAlmacenDAO;
import sv.edu.ues.occ.ingenieria.prn335_2025.inventario.web.core.entity.TipoAlmacen;
import sv.edu.ues.occ.ingenieria.prn335_2025.inventario.web.core.entity.TipoProducto;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class TipoAlmacenFrm implements Serializable {

    @Inject
    TipoAlmacenDAO taDao;

    List<TipoAlmacen> listaTipoAlmacen;

    protected String nombreBean = "Tipo de almacen";

    TipoAlmacen registro;

    @PostConstruct
    public void inicializar() {
        listaTipoAlmacen = taDao.findRange(0, Integer.MAX_VALUE);
    }

    public void btnGuardarHandler(ActionEvent event) {
        taDao.crear(registro);
    }

    public String getNombreBean() {
        return nombreBean;
    }

    public void setNombreBean(String nombreBean) {
        this.nombreBean = nombreBean;
    }

    public List<TipoAlmacen> getListaTipoAlmacen() {
        return listaTipoAlmacen;
    }

    public void setListaTipoAlmacen(List<TipoAlmacen> listaTipoAlmacen) {
        this.listaTipoAlmacen = listaTipoAlmacen;
    }

    public TipoAlmacen getRegistro() {
        return registro;
    }

    public void setRegistro(TipoAlmacen registro) {
        this.registro = registro;
    }
}
