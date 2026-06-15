package controlador;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import modelo.Usuario;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SeguridadBeanTest {

    @Mock
    private SesionBean sesionBean;

    private SeguridadBean seguridadBean;

    @BeforeEach
    void setUp() {
        seguridadBean = new SeguridadBean(sesionBean);
    }

    @Test
    void necesitaRedireccionDebeRetornarTrueCuandoNoEstaLogueado() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        assertTrue(seguridadBean.necesitaRedireccion());
    }

    @Test
    void necesitaRedireccionDebeRetornarFalseCuandoEstaLogueado() {
        when(sesionBean.isLoggedIn()).thenReturn(true);
        assertFalse(seguridadBean.necesitaRedireccion());
    }

    @Test
    void necesitaRedireccionConUsuarioLogueadoDebeSerFalse() {
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        when(sesionBean.isLoggedIn()).thenReturn(true);
        assertFalse(seguridadBean.necesitaRedireccion());
    }

    @Test
    void necesitaRedireccionSinSesionDebeSerTrue() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        assertTrue(seguridadBean.necesitaRedireccion());
    }

    @Test
    void constructorConSesionBeanDebeInicializarCorrectamente() {
        SeguridadBean bean = new SeguridadBean(sesionBean);
        assertNotNull(bean);
    }

    @Test
    void constructorVacioDebeCrearInstancia() {
        SeguridadBean bean = new SeguridadBean();
        assertNotNull(bean);
    }

    @Test
    void obtenerUrlRedireccionDebeRetornarLoginXhtml() {
        assertEquals("login.xhtml", seguridadBean.obtenerUrlRedireccion());
    }

    @Test
    void sesionActivaDebeRetornarTrueCuandoLogueado() {
        when(sesionBean.isLoggedIn()).thenReturn(true);
        assertTrue(seguridadBean.sesionActiva());
    }

    @Test
    void sesionActivaDebeRetornarFalseCuandoNoLogueado() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        assertFalse(seguridadBean.sesionActiva());
    }

    @Test
    void necesitaRedireccionEsOpuestoASesionActiva() {
        when(sesionBean.isLoggedIn()).thenReturn(true);
        assertFalse(seguridadBean.necesitaRedireccion());
        assertEquals(seguridadBean.sesionActiva(), !seguridadBean.necesitaRedireccion());
    }

    @Test
    void necesitaRedireccionDebeConsultarSesionBean() {
        when(sesionBean.isLoggedIn()).thenReturn(true);
        seguridadBean.necesitaRedireccion();
        verify(sesionBean).isLoggedIn();
    }

    @Test
    void sesionActivaDebeConsultarSesionBean() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        seguridadBean.sesionActiva();
        verify(sesionBean).isLoggedIn();
    }

    @Test
    void obtenerUrlRedireccionNoDebeRetornarNull() {
        assertNotNull(seguridadBean.obtenerUrlRedireccion());
    }

    @Test
    void obtenerUrlRedireccionNoDebeRetornarVacio() {
        assertFalse(seguridadBean.obtenerUrlRedireccion().isEmpty());
    }

    @Test
    void sesionActivaCuandoUsuarioEsNullDebeSerFalse() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        assertFalse(seguridadBean.sesionActiva());
    }

    @Test
    void necesitaRedireccionLlamadaDosvecesDebeSerConsistente() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        assertTrue(seguridadBean.necesitaRedireccion());
        assertTrue(seguridadBean.necesitaRedireccion());
    }

    @Test
    void verificarSesionNoDebeLanzarExcepcionCuandoEstaLogueado() {

        when(sesionBean.isLoggedIn()).thenReturn(true);
        assertDoesNotThrow(() -> seguridadBean.verificarSesion());
    }

    @Test
    void verificarSesionCuandoLogueadoNoDebeRedirigir() throws IOException {

        when(sesionBean.isLoggedIn()).thenReturn(true);

        assertDoesNotThrow(() -> seguridadBean.verificarSesion());
    }

    @Test
    void necesitaRedireccionDevuelveTrueYSesionActivaDevuelveFalseParaMismoEstado() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        boolean necesita = seguridadBean.necesitaRedireccion();
        boolean activa = seguridadBean.sesionActiva();
        assertTrue(necesita);
        assertFalse(activa);
        assertNotEquals(necesita, activa);
    }

    @Test
    void sesionActivaYNecesitaRedireccionSonComplementarios() {
        when(sesionBean.isLoggedIn()).thenReturn(true);
        assertEquals(!seguridadBean.necesitaRedireccion(), seguridadBean.sesionActiva());
    }

    @Test
    void obtenerUrlRedireccionDebeContenerXhtml() {
        assertTrue(seguridadBean.obtenerUrlRedireccion().contains(".xhtml"));
    }

    @Test
    void necesitaRedireccionConsultaSesionBeanCadaVez() {
        when(sesionBean.isLoggedIn()).thenReturn(false);
        seguridadBean.necesitaRedireccion();
        seguridadBean.necesitaRedireccion();
        verify(sesionBean, times(2)).isLoggedIn();
    }

    @Test
    void sesionActivaConsultaSesionBeanCadaVez() {
        when(sesionBean.isLoggedIn()).thenReturn(true);
        seguridadBean.sesionActiva();
        seguridadBean.sesionActiva();
        verify(sesionBean, times(2)).isLoggedIn();
    }
}
