package controlador;

import dao.UsuarioDAO;
import jakarta.faces.application.FacesMessage;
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
public class RegistroBeanTest {

    @Mock
    private UsuarioDAO usuarioDAO;

    private RegistroBean registroBean;

    @BeforeEach
    void setUp() {
        registroBean = new RegistroBean(usuarioDAO);
    }

    @Test
    void usernameDisponibleDebeRetornarTrueCuandoNoExiste() {
        when(usuarioDAO.buscarPorUsername("nuevo")).thenReturn(null);
        assertTrue(registroBean.usernameDisponible("nuevo"));
    }

    @Test
    void usernameDisponibleDebeRetornarFalseCuandoExiste() {
        Usuario existente = new Usuario();
        when(usuarioDAO.buscarPorUsername("admin")).thenReturn(existente);
        assertFalse(registroBean.usernameDisponible("admin"));
    }

    @Test
    void emailDisponibleDebeRetornarTrueCuandoNoExiste() {
        when(usuarioDAO.buscarPorEmail("nuevo@test.com")).thenReturn(null);
        assertTrue(registroBean.emailDisponible("nuevo@test.com"));
    }

    @Test
    void emailDisponibleDebeRetornarFalseCuandoExiste() {
        Usuario existente = new Usuario();
        when(usuarioDAO.buscarPorEmail("admin@test.com")).thenReturn(existente);
        assertFalse(registroBean.emailDisponible("admin@test.com"));
    }

    @Test
    void hashPasswordDebeGenerarHashValido() {
        String raw = "password123";
        String hashed = registroBean.hashPassword(raw);
        assertNotNull(hashed);
        assertTrue(BCrypt.checkpw(raw, hashed));
    }

    @Test
    void hashPasswordDebeGenerarHashDiferenteCadaVez() {
        String raw = "password123";
        String hash1 = registroBean.hashPassword(raw);
        String hash2 = registroBean.hashPassword(raw);
        assertNotEquals(hash1, hash2);
    }

    @Test
    void getSetUserDebeGuardarValor() {
        Usuario usuario = new Usuario();
        usuario.setUsername("test");
        registroBean.setUser(usuario);
        assertEquals("test", registroBean.getUser().getUsername());
    }

    @Test
    void userNoDebeSerNullPorDefecto() {
        assertNotNull(registroBean.getUser());
    }

    @Test
    void usernameDebeGuardarseEnUsuario() {
        registroBean.getUser().setUsername("queso");
        assertEquals("queso", registroBean.getUser().getUsername());
    }

    @Test
    void emailDebeGuardarseEnUsuario() {
        registroBean.getUser().setEmail("queso@test.com");
        assertEquals("queso@test.com", registroBean.getUser().getEmail());
    }

    @Test
    void procesarRegistroDebeRetornarTrueCuandoDatosDisponibles() {
        Usuario usuario = new Usuario();
        usuario.setUsername("nuevo");
        usuario.setEmail("nuevo@test.com");
        usuario.setPassword("pass123");
        when(usuarioDAO.buscarPorUsername("nuevo")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("nuevo@test.com")).thenReturn(null);
        boolean resultado = registroBean.procesarRegistro(usuario);
        assertTrue(resultado);
        verify(usuarioDAO).save(usuario);
    }

    @Test
    void procesarRegistroDebeRetornarFalseCuandoUsernameOcupado() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setEmail("nuevo@test.com");
        when(usuarioDAO.buscarPorUsername("admin")).thenReturn(new Usuario());
        boolean resultado = registroBean.procesarRegistro(usuario);
        assertFalse(resultado);
        verify(usuarioDAO, never()).save(any());
    }

    @Test
    void procesarRegistroDebeRetornarFalseCuandoEmailOcupado() {
        Usuario usuario = new Usuario();
        usuario.setUsername("nuevo");
        usuario.setEmail("ocupado@test.com");
        when(usuarioDAO.buscarPorUsername("nuevo")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("ocupado@test.com")).thenReturn(new Usuario());
        boolean resultado = registroBean.procesarRegistro(usuario);
        assertFalse(resultado);
        verify(usuarioDAO, never()).save(any());
    }

    @Test
    void procesarRegistroDebeHashearPasswordAntesDeGuardar() {
        Usuario usuario = new Usuario();
        usuario.setUsername("nuevo");
        usuario.setEmail("nuevo@test.com");
        usuario.setPassword("plain123");
        when(usuarioDAO.buscarPorUsername("nuevo")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("nuevo@test.com")).thenReturn(null);
        registroBean.procesarRegistro(usuario);
        assertNotEquals("plain123", usuario.getPassword());
        assertTrue(BCrypt.checkpw("plain123", usuario.getPassword()));
    }

    @Test
    void procesarRegistroDebeAsignarRolUser() {
        Usuario usuario = new Usuario();
        usuario.setUsername("nuevo");
        usuario.setEmail("nuevo@test.com");
        usuario.setPassword("pass123");
        when(usuarioDAO.buscarPorUsername("nuevo")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("nuevo@test.com")).thenReturn(null);
        registroBean.procesarRegistro(usuario);
        assertEquals("USER", usuario.getRole());
    }

    @Test
    void procesarRegistroConUsernameNullDebeRetornarFalse() {
        Usuario usuario = new Usuario();
        usuario.setUsername(null);
        usuario.setEmail("test@test.com");
        when(usuarioDAO.buscarPorUsername(null)).thenReturn(new Usuario());
        boolean resultado = registroBean.procesarRegistro(usuario);
        assertFalse(resultado);
        verify(usuarioDAO, never()).save(any());
    }

    @Test
    void procesarRegistroExitosoDebeGuardarConRolYHash() {
        Usuario usuario = new Usuario();
        usuario.setUsername("sergio");
        usuario.setEmail("sergio@test.com");
        usuario.setPassword("mipass");
        when(usuarioDAO.buscarPorUsername("sergio")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("sergio@test.com")).thenReturn(null);
        boolean resultado = registroBean.procesarRegistro(usuario);
        assertTrue(resultado);
        assertEquals("USER", usuario.getRole());
        assertNotEquals("mipass", usuario.getPassword());
        verify(usuarioDAO).save(usuario);
    }

    @Test
    void hashPasswordNoDebeRetornarStringVacio() {
        String hash = registroBean.hashPassword("cualquierCosa");
        assertFalse(hash.isEmpty());
    }

    @Test
    void procesarRegistroEmailOcupadoNoDebeGuardar() {
        Usuario u = new Usuario();
        u.setUsername("libre");
        u.setEmail("ocupado@mail.com");
        when(usuarioDAO.buscarPorUsername("libre")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("ocupado@mail.com")).thenReturn(new Usuario());
        registroBean.procesarRegistro(u);
        verify(usuarioDAO, never()).save(any());
    }

    @Test
    void usernameDisponibleLlamaAlDAO() {
        when(usuarioDAO.buscarPorUsername("test")).thenReturn(null);
        registroBean.usernameDisponible("test");
        verify(usuarioDAO).buscarPorUsername("test");
    }

    @Test
    void emailDisponibleLlamaAlDAO() {
        when(usuarioDAO.buscarPorEmail("a@b.com")).thenReturn(null);
        registroBean.emailDisponible("a@b.com");
        verify(usuarioDAO).buscarPorEmail("a@b.com");
    }

    @Test
    void hashPasswordDebeEmpezarCon2a() {
        String hash = registroBean.hashPassword("test");
        assertTrue(hash.startsWith("$2a$"));
    }

    @Test
    void procesarRegistroDebeVerificarUsernameAntesQueEmail() {
        Usuario usuario = new Usuario();
        usuario.setUsername("ocupado");
        usuario.setEmail("libre@test.com");
        when(usuarioDAO.buscarPorUsername("ocupado")).thenReturn(new Usuario());
        registroBean.procesarRegistro(usuario);
        verify(usuarioDAO, never()).buscarPorEmail(any());
    }

    @Test
    void procesarRegistroExitosoDebeCallSaveUnaVez() {
        Usuario usuario = new Usuario();
        usuario.setUsername("unico");
        usuario.setEmail("unico@test.com");
        usuario.setPassword("pass");
        when(usuarioDAO.buscarPorUsername("unico")).thenReturn(null);
        when(usuarioDAO.buscarPorEmail("unico@test.com")).thenReturn(null);
        registroBean.procesarRegistro(usuario);
        verify(usuarioDAO, times(1)).save(usuario);
    }

    @Test
    void setUserReemplazaInstanciaAnterior() {
        Usuario original = registroBean.getUser();
        Usuario nuevo = new Usuario();
        nuevo.setUsername("nuevo");
        registroBean.setUser(nuevo);
        assertNotSame(original, registroBean.getUser());
        assertEquals("nuevo", registroBean.getUser().getUsername());
    }

    @Test
    void procesarRegistroFallidoNoModificaPassword() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setEmail("test@test.com");
        usuario.setPassword("plainPassword");
        when(usuarioDAO.buscarPorUsername("admin")).thenReturn(new Usuario());
        registroBean.procesarRegistro(usuario);
        assertEquals("plainPassword", usuario.getPassword());
    }

    @Test
    void constructorVacioDebeCrearInstanciaNoNull() {
        RegistroBean bean = new RegistroBean();
        assertNotNull(bean);
    }

    @Test
    void constructorVacioDebeInicializarUserNoNull() {
        RegistroBean bean = new RegistroBean();
        assertNotNull(bean.getUser());
    }

    @Test
    void crearMensajeErrorDebeRetornarMensajeNoNull() {
        FacesMessage msg = registroBean.crearMensajeError();
        assertNotNull(msg);
    }

    @Test
    void crearMensajeErrorDebeSerSeverityError() {
        FacesMessage msg = registroBean.crearMensajeError();
        assertEquals(FacesMessage.SEVERITY_ERROR, msg.getSeverity());
    }

    @Test
    void crearMensajeErrorDebeTenerSummaryCorrecta() {
        FacesMessage msg = registroBean.crearMensajeError();
        assertEquals("Error de registro", msg.getSummary());
    }

    @Test
    void crearMensajeErrorDebeTenerDetailCorrecto() {
        FacesMessage msg = registroBean.crearMensajeError();
        assertEquals("Usuario o correo ya registrado.", msg.getDetail());
    }

    @Test
    void crearMensajeExitoDebeRetornarMensajeNoNull() {
        FacesMessage msg = registroBean.crearMensajeExito();
        assertNotNull(msg);
    }

    @Test
    void crearMensajeExitoDebeSerSeverityInfo() {
        FacesMessage msg = registroBean.crearMensajeExito();
        assertEquals(FacesMessage.SEVERITY_INFO, msg.getSeverity());
    }

    @Test
    void crearMensajeExitoDebeTenerSummaryCorrecta() {
        FacesMessage msg = registroBean.crearMensajeExito();
        assertEquals("Registro exitoso", msg.getSummary());
    }

    @Test
    void crearMensajeExitoDebeTenerDetailCorrecto() {
        FacesMessage msg = registroBean.crearMensajeExito();
        assertEquals("Ahora puedes iniciar sesion", msg.getDetail());
    }
}
