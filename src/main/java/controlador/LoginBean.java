package controlador;

import dao.LoginDAO;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import modelo.Usuario;
import org.mindrot.jbcrypt.BCrypt;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ResourceBundle;

@Named
@ViewScoped
public class LoginBean implements Serializable {

    private String username;
    private String password;

    @Inject
    private SesionBean sesionBean;
    private LoginDAO loginDAO;

    public LoginBean() {
        this.loginDAO = new LoginDAO();
    }

    public LoginBean(LoginDAO loginDAO, SesionBean sesionBean) {
        this.loginDAO = loginDAO;
        this.sesionBean = sesionBean;
    }

    public Usuario autenticar(String username, String password) {
        Usuario user = loginDAO.buscarPorUsername(username);
        if (user != null && BCrypt.checkpw(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    public boolean verificarPassword(String raw, String hashed) {
        return BCrypt.checkpw(raw, hashed);
    }

    public String procesarLogin(String username, String password) {
        Usuario user = autenticar(username, password);
        if (user != null) {
            sesionBean.setUsuario(user);
            return "peliculas.xhtml?faces-redirect=true";
        }
        return null;
    }

    public FacesMessage crearMensajeBienvenido(String usuario, String titulo) {
        return new FacesMessage(FacesMessage.SEVERITY_INFO, titulo, usuario);
    }

    public FacesMessage crearMensajeLoginError(String titulo, String detalle) {
        return new FacesMessage(FacesMessage.SEVERITY_ERROR, titulo, detalle);
    }

    public String ejecutarLogin(FacesContext fc, String bienvenido, String errorTitulo, String errorMsg) {
        String destino = procesarLogin(username, password);
        if (destino != null) {
            fc.addMessage(null, crearMensajeBienvenido(username, bienvenido));
            return destino;
        }
        fc.addMessage(null, crearMensajeLoginError(errorTitulo, errorMsg));
        return null;
    }

    public String login() {
        FacesContext fc = FacesContext.getCurrentInstance();
        ResourceBundle bundle = fc.getApplication().getResourceBundle(fc, "msgs");
        return ejecutarLogin(
                fc,
                bundle.getString("app.login.bienvenido"),
                bundle.getString("app.login.error.titulo"),
                bundle.getString("app.login.errorMsg"));
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
