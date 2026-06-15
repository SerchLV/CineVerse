package controlador;

import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.FacesContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class IdiomaBeanTest {

    @Mock
    private FacesContext facesContext;

    @Mock
    private UIViewRoot viewRoot;

    private IdiomaBean idiomaBean;

    @BeforeEach
    void setUp() {
        idiomaBean = new IdiomaBean();
    }

    @Test
    void idiomaDebeSerEsPorDefecto() {
        assertEquals("es", idiomaBean.getIdioma());
    }

    @Test
    void getIdiomaDebeRetornarValorNoNull() {
        assertNotNull(idiomaBean.getIdioma());
    }

    @Test
    void setIdiomaInternoDebeActualizarIdioma() {
        idiomaBean.setIdiomaInterno("en");
        assertEquals("en", idiomaBean.getIdioma());
    }

    @Test
    void setIdiomaInternoAPortugues() {
        idiomaBean.setIdiomaInterno("pt");
        assertEquals("pt", idiomaBean.getIdioma());
    }

    @Test
    void getIdiomaActualDebeRetornarMismoQueGetIdioma() {
        assertEquals(idiomaBean.getIdioma(), idiomaBean.getIdiomaActual());
    }

    @Test
    void setIdiomaInternoVariasVecesDebeGuardarElUltimo() {
        idiomaBean.setIdiomaInterno("en");
        idiomaBean.setIdiomaInterno("pt");
        idiomaBean.setIdiomaInterno("es");
        assertEquals("es", idiomaBean.getIdioma());
    }

    @Test
    void idiomaActualDebeSerEsPorDefecto() {
        assertEquals("es", idiomaBean.getIdiomaActual());
    }

    @Test
    void idiomaActualDebeReflejarCambioAPt() {
        idiomaBean.setIdiomaInterno("pt");
        assertEquals("pt", idiomaBean.getIdiomaActual());
    }

    @Test
    void idiomaActualDebeReflejarCambioAEn() {
        idiomaBean.setIdiomaInterno("en");
        assertEquals("en", idiomaBean.getIdiomaActual());
    }

    @Test
    void constructorDebeCrearInstanciaValida() {
        IdiomaBean nuevo = new IdiomaBean();
        assertNotNull(nuevo);
        assertEquals("es", nuevo.getIdioma());
    }

    @Test
    void dosInstanciasIndependientesNoCruzanEstado() {
        IdiomaBean otro = new IdiomaBean();
        idiomaBean.setIdiomaInterno("en");
        otro.setIdiomaInterno("pt");
        assertEquals("en", idiomaBean.getIdioma());
        assertEquals("pt", otro.getIdioma());
    }

    // --- aplicarLocaleConContexto: fc null ---
    @Test
    void aplicarLocaleConContextoNullDebeRetornarNull() {
        assertNull(idiomaBean.aplicarLocaleConContexto(null));
    }

    @Test
    void aplicarLocaleConContextoNullNoDebeLanzarExcepcion() {
        assertDoesNotThrow(() -> idiomaBean.aplicarLocaleConContexto(null));
    }

    // --- aplicarLocaleConContexto: viewRoot null ---
    @Test
    void aplicarLocaleConViewRootNullDebeRetornarNull() {
        when(facesContext.getViewRoot()).thenReturn(null);
        assertNull(idiomaBean.aplicarLocaleConContexto(facesContext));
    }

    @Test
    void aplicarLocaleConViewRootNullNoDebeLanzarExcepcion() {
        when(facesContext.getViewRoot()).thenReturn(null);
        assertDoesNotThrow(() -> idiomaBean.aplicarLocaleConContexto(facesContext));
    }

    // --- aplicarLocaleConContexto: viewRoot valido ---
    @Test
    void aplicarLocaleConViewRootValidoDebeSetLocale() {
        when(facesContext.getViewRoot()).thenReturn(viewRoot);
        idiomaBean.setIdiomaInterno("en");
        idiomaBean.aplicarLocaleConContexto(facesContext);
        verify(viewRoot).setLocale(new Locale("en"));
    }

    @Test
    void aplicarLocaleConViewRootValidoDebeRetornarNull() {
        when(facesContext.getViewRoot()).thenReturn(viewRoot);
        assertNull(idiomaBean.aplicarLocaleConContexto(facesContext));
    }

    @Test
    void aplicarLocaleConViewRootValidoUsaIdiomaActual() {
        when(facesContext.getViewRoot()).thenReturn(viewRoot);
        idiomaBean.setIdiomaInterno("pt");
        idiomaBean.aplicarLocaleConContexto(facesContext);
        verify(viewRoot).setLocale(new Locale("pt"));
    }

    // --- cambiarIdiomaConContexto ---
    @Test
    void cambiarIdiomaConContextoDebeActualizarIdioma() {
        when(facesContext.getViewRoot()).thenReturn(null);
        idiomaBean.cambiarIdiomaConContexto("en", facesContext);
        assertEquals("en", idiomaBean.getIdioma());
    }

    @Test
    void cambiarIdiomaConContextoAPortugues() {
        when(facesContext.getViewRoot()).thenReturn(null);
        idiomaBean.cambiarIdiomaConContexto("pt", facesContext);
        assertEquals("pt", idiomaBean.getIdioma());
    }

    @Test
    void cambiarIdiomaConContextoDebeSetLocale() {
        when(facesContext.getViewRoot()).thenReturn(viewRoot);
        idiomaBean.cambiarIdiomaConContexto("en", facesContext);
        verify(viewRoot).setLocale(new Locale("en"));
    }

    @Test
    void cambiarIdiomaConContextoDebeActualizarIdiomaActual() {
        when(facesContext.getViewRoot()).thenReturn(null);
        idiomaBean.cambiarIdiomaConContexto("pt", facesContext);
        assertEquals("pt", idiomaBean.getIdiomaActual());
    }

    @Test
    void cambiarIdiomaConContextoVariasVecesGuardaElUltimo() {
        when(facesContext.getViewRoot()).thenReturn(null);
        idiomaBean.cambiarIdiomaConContexto("en", facesContext);
        idiomaBean.cambiarIdiomaConContexto("pt", facesContext);
        idiomaBean.cambiarIdiomaConContexto("es", facesContext);
        assertEquals("es", idiomaBean.getIdioma());
    }

    // --- initConContexto ---
    @Test
    void initConContextoNullNoDebeLanzarExcepcion() {
        assertDoesNotThrow(() -> idiomaBean.initConContexto(null));
    }

    @Test
    void initConContextoConViewRootNullNoDebeLanzarExcepcion() {
        when(facesContext.getViewRoot()).thenReturn(null);
        assertDoesNotThrow(() -> idiomaBean.initConContexto(facesContext));
    }

    @Test
    void initConContextoConViewRootValidoDebeSetLocale() {
        when(facesContext.getViewRoot()).thenReturn(viewRoot);
        idiomaBean.initConContexto(facesContext);
        verify(viewRoot).setLocale(new Locale("es"));
    }

    @Test
    void initConContextoNoModificaIdiomaPorDefecto() {
        when(facesContext.getViewRoot()).thenReturn(null);
        idiomaBean.initConContexto(facesContext);
        assertEquals("es", idiomaBean.getIdioma());
    }

    @Test
    void setIdiomaInternoDebeActualizarGetIdiomaActual() {
        idiomaBean.setIdiomaInterno("en");
        assertEquals("en", idiomaBean.getIdiomaActual());
        assertEquals(idiomaBean.getIdioma(), idiomaBean.getIdiomaActual());
    }

    @Test
    void idiomaInicialDebeSerEs() {
        IdiomaBean nuevo = new IdiomaBean();
        assertEquals("es", nuevo.getIdioma());
        assertEquals("es", nuevo.getIdiomaActual());
    }
}
