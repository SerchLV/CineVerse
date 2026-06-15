package controlador;

import modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SesionBeanTest {

    private SesionBean sesionBean;

    @BeforeEach
    void setUp() {
        sesionBean = new SesionBean();
    }

    @Test
    void usuarioDebeSerNullPorDefecto() {
        assertNull(sesionBean.getUsuario());
    }

    @Test
    void isLoggedInDebeSerFalseCuandoNoHayUsuario() {
        assertFalse(sesionBean.isLoggedIn());
    }

    @Test
    void isLoggedInDebeSerTrueCuandoHayUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        sesionBean.setUsuario(usuario);
        assertTrue(sesionBean.isLoggedIn());
    }

    @Test
    void setGetUsuarioDebeGuardarValor() {
        Usuario usuario = new Usuario();
        usuario.setUsername("queso");
        sesionBean.setUsuario(usuario);
        assertEquals("queso", sesionBean.getUsuario().getUsername());
    }

    @Test
    void logoutDebeEliminarUsuario() {
        Usuario usuario = new Usuario();
        sesionBean.setUsuario(usuario);
        sesionBean.logout();
        assertNull(sesionBean.getUsuario());
    }

    @Test
    void logoutDebeRetornarRedirect() {
        String resultado = sesionBean.logout();
        assertEquals("login.xhtml?faces-redirect=true", resultado);
    }

    @Test
    void logoutDebeDejarSesionCerrada() {
        Usuario usuario = new Usuario();
        sesionBean.setUsuario(usuario);
        sesionBean.logout();
        assertFalse(sesionBean.isLoggedIn());
    }
}
