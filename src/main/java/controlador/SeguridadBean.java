package controlador;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;

@Named
@RequestScoped
public class SeguridadBean implements Serializable {

    @Inject
    private SesionBean sesionBean;

    public SeguridadBean() {
    }

    public SeguridadBean(SesionBean sesionBean) {
        this.sesionBean = sesionBean;
    }

    public boolean necesitaRedireccion() {
        return !sesionBean.isLoggedIn();
    }

    public void verificarSesion() throws IOException {
        if (necesitaRedireccion()) {
            FacesContext.getCurrentInstance()
                    .getExternalContext()
                    .redirect("login.xhtml");
        }
    }

    public String obtenerUrlRedireccion() {
        return "login.xhtml";
    }

    public boolean sesionActiva() {
        return sesionBean.isLoggedIn();
    }
}
