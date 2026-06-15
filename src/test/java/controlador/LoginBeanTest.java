package controlador;

import dao.LoginDAO;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mindrot.jbcrypt.BCrypt;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoginBeanTest {

    @Mock
    private LoginDAO loginDAO;

    @Mock
    private SesionBean sesionBean;

    @Mock
    private FacesContext facesContext;

    private LoginBean loginBean;

    @BeforeEach
    void setUp() {
        loginBean = new LoginBean(loginDAO, sesionBean);
    }

    @Test
    void autenticarDebeRetornarUsuarioCuandoCredencialesCorrectas() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("123", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        Usuario resultado = loginBean.autenticar("admin", "123");
        assertNotNull(resultado);
        assertEquals("admin", resultado.getUsername());
    }

    @Test
    void autenticarDebeRetornarNullCuandoUsuarioNoExiste() {
        when(loginDAO.buscarPorUsername("noexiste")).thenReturn(null);
        assertNull(loginBean.autenticar("noexiste", "123"));
    }

    @Test
    void autenticarDebeRetornarNullCuandoPasswordIncorrecta() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("correcta", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        assertNull(loginBean.autenticar("admin", "incorrecta"));
    }

    @Test
    void verificarPasswordDebeRetornarTrueCuandoEsCorrecta() {
        String raw = "mipassword";
        String hashed = BCrypt.hashpw(raw, BCrypt.gensalt());
        assertTrue(loginBean.verificarPassword(raw, hashed));
    }

    @Test
    void verificarPasswordDebeRetornarFalseCuandoEsIncorrecta() {
        String hashed = BCrypt.hashpw("correcta", BCrypt.gensalt());
        assertFalse(loginBean.verificarPassword("incorrecta", hashed));
    }

    @Test
    void getSetUsernameDebeGuardarValor() {
        loginBean.setUsername("admin");
        assertEquals("admin", loginBean.getUsername());
    }

    @Test
    void getSetPasswordDebeGuardarValor() {
        loginBean.setPassword("mipassword");
        assertEquals("mipassword", loginBean.getPassword());
    }

    @Test
    void usernameDebeSerNullPorDefecto() {
        assertNull(loginBean.getUsername());
    }

    @Test
    void passwordDebeSerNullPorDefecto() {
        assertNull(loginBean.getPassword());
    }

    @Test
    void procesarLoginDebeRetornarRedirectCuandoCredencialesCorrectas() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("123", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        String resultado = loginBean.procesarLogin("admin", "123");
        assertEquals("peliculas.xhtml?faces-redirect=true", resultado);
        verify(sesionBean).setUsuario(usuario);
    }

    @Test
    void procesarLoginDebeRetornarNullCuandoUsuarioNoExiste() {
        when(loginDAO.buscarPorUsername("noexiste")).thenReturn(null);
        assertNull(loginBean.procesarLogin("noexiste", "123"));
        verify(sesionBean, never()).setUsuario(any());
    }

    @Test
    void procesarLoginDebeRetornarNullCuandoPasswordIncorrecta() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("correcta", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        assertNull(loginBean.procesarLogin("admin", "incorrecta"));
        verify(sesionBean, never()).setUsuario(any());
    }

    @Test
    void procesarLoginDebeGuardarUsuarioEnSesion() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("123", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        loginBean.procesarLogin("admin", "123");
        verify(sesionBean).setUsuario(usuario);
    }

    @Test
    void procesarLoginConPasswordVaciaDebeRetornarNull() {
        when(loginDAO.buscarPorUsername("admin")).thenReturn(null);
        assertNull(loginBean.procesarLogin("admin", ""));
    }

    @Test
    void autenticarConPasswordVaciaDebeRetornarNull() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("correcta", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        assertNull(loginBean.autenticar("admin", ""));
    }

    @Test
    void autenticarRetornaElMismoUsuarioDelDAO() {
        Usuario usuario = new Usuario();
        usuario.setUsername("testuser");
        usuario.setPassword(BCrypt.hashpw("testpass", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("testuser")).thenReturn(usuario);
        assertSame(usuario, loginBean.autenticar("testuser", "testpass"));
    }

    @Test
    void constructorVacioDebeCrearInstanciaNoNull() {
        LoginBean bean = new LoginBean();
        assertNotNull(bean);
    }

    @Test
    void constructorVacioDebeInicializarUsernameNull() {
        assertNull(new LoginBean().getUsername());
    }

    @Test
    void constructorVacioDebeInicializarPasswordNull() {
        assertNull(new LoginBean().getPassword());
    }

    @Test
    void crearMensajeBienvenidoDebeRetornarMensajeNoNull() {
        assertNotNull(loginBean.crearMensajeBienvenido("admin", "Bienvenido"));
    }

    @Test
    void crearMensajeBienvenidoDebeSerSeverityInfo() {
        FacesMessage msg = loginBean.crearMensajeBienvenido("admin", "Bienvenido");
        assertEquals(FacesMessage.SEVERITY_INFO, msg.getSeverity());
    }

    @Test
    void crearMensajeBienvenidoDebeTenerSummaryCorrecto() {
        FacesMessage msg = loginBean.crearMensajeBienvenido("admin", "Bienvenido");
        assertEquals("Bienvenido", msg.getSummary());
    }

    @Test
    void crearMensajeBienvenidoDebeTenerDetailConUsuario() {
        FacesMessage msg = loginBean.crearMensajeBienvenido("admin", "Bienvenido");
        assertEquals("admin", msg.getDetail());
    }

    @Test
    void crearMensajeLoginErrorDebeRetornarMensajeNoNull() {
        assertNotNull(loginBean.crearMensajeLoginError("Error", "Credenciales incorrectas"));
    }

    @Test
    void crearMensajeLoginErrorDebeSerSeverityError() {
        FacesMessage msg = loginBean.crearMensajeLoginError("Error", "Credenciales incorrectas");
        assertEquals(FacesMessage.SEVERITY_ERROR, msg.getSeverity());
    }

    @Test
    void crearMensajeLoginErrorDebeTenerSummaryCorrecto() {
        FacesMessage msg = loginBean.crearMensajeLoginError("Error de login", "Detalle");
        assertEquals("Error de login", msg.getSummary());
    }

    @Test
    void crearMensajeLoginErrorDebeTenerDetailCorrecto() {
        FacesMessage msg = loginBean.crearMensajeLoginError("Error", "Credenciales incorrectas");
        assertEquals("Credenciales incorrectas", msg.getDetail());
    }

    @Test
    void ejecutarLoginExitosoDebeRetornarRedirect() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("123", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        loginBean.setUsername("admin");
        loginBean.setPassword("123");

        String resultado = loginBean.ejecutarLogin(facesContext, "Bienvenido", "Error", "Credenciales incorrectas");

        assertEquals("peliculas.xhtml?faces-redirect=true", resultado);
    }

    @Test
    void ejecutarLoginExitosoDebeAgregarMensajeInfo() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("123", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        loginBean.setUsername("admin");
        loginBean.setPassword("123");

        loginBean.ejecutarLogin(facesContext, "Bienvenido", "Error", "Credenciales incorrectas");

        verify(facesContext).addMessage(eq(null), argThat(msg
                -> msg.getSeverity().equals(FacesMessage.SEVERITY_INFO)));
    }

    @Test
    void ejecutarLoginFallidoDebeRetornarNull() {
        when(loginDAO.buscarPorUsername("admin")).thenReturn(null);
        loginBean.setUsername("admin");
        loginBean.setPassword("mal");

        String resultado = loginBean.ejecutarLogin(facesContext, "Bienvenido", "Error", "Credenciales incorrectas");

        assertNull(resultado);
    }

    @Test
    void ejecutarLoginFallidoDebeAgregarMensajeError() {
        when(loginDAO.buscarPorUsername("admin")).thenReturn(null);
        loginBean.setUsername("admin");
        loginBean.setPassword("mal");

        loginBean.ejecutarLogin(facesContext, "Bienvenido", "Error", "Credenciales incorrectas");

        verify(facesContext).addMessage(eq(null), argThat(msg
                -> msg.getSeverity().equals(FacesMessage.SEVERITY_ERROR)));
    }

    @Test
    void ejecutarLoginExitosoDebeGuardarUsuarioEnSesion() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword(BCrypt.hashpw("123", BCrypt.gensalt()));
        when(loginDAO.buscarPorUsername("admin")).thenReturn(usuario);
        loginBean.setUsername("admin");
        loginBean.setPassword("123");

        loginBean.ejecutarLogin(facesContext, "Bienvenido", "Error", "Credenciales incorrectas");

        verify(sesionBean).setUsuario(usuario);
    }

    @Test
    void ejecutarLoginFallidoNoDebeGuardarSesion() {
        when(loginDAO.buscarPorUsername("nadie")).thenReturn(null);
        loginBean.setUsername("nadie");
        loginBean.setPassword("pass");

        loginBean.ejecutarLogin(facesContext, "Bienvenido", "Error", "Credenciales incorrectas");

        verify(sesionBean, never()).setUsuario(any());
    }
}
