package controlador;

import dao.UsuarioDAO;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import modelo.Usuario;
import org.mindrot.jbcrypt.BCrypt;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;

@Named
@ViewScoped
public class RegistroBean implements Serializable {

    private Usuario user = new Usuario();
    private UsuarioDAO usuarioDAO;

    public RegistroBean() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public RegistroBean(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    public boolean usernameDisponible(String username) {
        return usuarioDAO.buscarPorUsername(username) == null;
    }

    public boolean emailDisponible(String email) {
        return usuarioDAO.buscarPorEmail(email) == null;
    }

    public String hashPassword(String raw) {
        return BCrypt.hashpw(raw, BCrypt.gensalt());
    }

    public boolean procesarRegistro(Usuario usuario) {
        if (!usernameDisponible(usuario.getUsername())) {
            return false;
        }
        if (!emailDisponible(usuario.getEmail())) {
            return false;
        }
        usuario.setPassword(hashPassword(usuario.getPassword()));
        usuario.setRole("USER");
        usuarioDAO.save(usuario);
        return true;
    }

    public FacesMessage crearMensajeError() {
        return new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Error de registro",
                "Usuario o correo ya registrado.");
    }

    public FacesMessage crearMensajeExito() {
        return new FacesMessage(
                FacesMessage.SEVERITY_INFO,
                "Registro exitoso",
                "Ahora puedes iniciar sesion");
    }

    public String registro() {
        boolean exitoso = procesarRegistro(user);
        if (!exitoso) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, crearMensajeError());
            return null;
        }
        FacesContext.getCurrentInstance()
                .addMessage(null, crearMensajeExito());
        return "login.xhtml?faces-redirect=true";
    }

    public Usuario getUser() {
        return user;
    }

    public void setUser(Usuario user) {
        this.user = user;
    }
}
