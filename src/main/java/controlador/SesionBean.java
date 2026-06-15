package controlador;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import modelo.Usuario;

import java.io.Serializable;

@Named
@SessionScoped
public class SesionBean implements Serializable {

    private Usuario usuario;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public boolean isLoggedIn() {
        return usuario != null;
    }

    public String logout() {
        usuario = null;

        return "login.xhtml?faces-redirect=true";
    }
}
