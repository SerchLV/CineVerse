package controlador;

import dao.MovieDAO;
import modelo.Movie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MostrarPeliBeanTest {

    @Mock
    private MovieDAO movieDAO;

    private MostrarPeliBean bean;

    @BeforeEach
    void setUp() {
        bean = new MostrarPeliBean(movieDAO);
    }

    @Test
    void idDebeSerNullPorDefecto() {
        assertNull(bean.getId());
    }

    @Test
    void peliculaDebeSerNullPorDefecto() {
        assertNull(bean.getPelicula());
    }

    @Test
    void setIdDebeCargarPelicula() {
        Movie movie = new Movie();
        movie.setTitulo("El Conjuro");

        when(movieDAO.findById(1L)).thenReturn(movie);

        bean.setId(1L);

        assertEquals(1L, bean.getId());
        assertNotNull(bean.getPelicula());
        assertEquals("El Conjuro", bean.getPelicula().getTitulo());
    }

    @Test
    void cargarConIdNullNoDebeConsultarDAO() {
        bean.cargar();
        verify(movieDAO, never()).findById(any());
        assertNull(bean.getPelicula());
    }

    @Test
    void cargarConIdValidoDebeConsultarDAO() {
        Movie movie = new Movie();
        when(movieDAO.findById(5L)).thenReturn(movie);

        bean.setId(5L);
        bean.cargar();

        verify(movieDAO, atLeastOnce()).findById(5L);
    }

    @Test
    void setIdConPeliculaInexistenteDebeRetornarNull() {
        when(movieDAO.findById(99L)).thenReturn(null);

        bean.setId(99L);

        assertNull(bean.getPelicula());
    }

    @Test
    void setIdDebeActualizarId() {
        Movie movie = new Movie();
        when(movieDAO.findById(3L)).thenReturn(movie);

        bean.setId(3L);

        assertEquals(3L, bean.getId());
    }

    @Test
    void peliculaDebeActualizarseAlCambiarId() {
        Movie movie1 = new Movie();
        movie1.setTitulo("Avatar");
        Movie movie2 = new Movie();
        movie2.setTitulo("Batman");

        when(movieDAO.findById(1L)).thenReturn(movie1);
        when(movieDAO.findById(2L)).thenReturn(movie2);

        bean.setId(1L);
        assertEquals("Avatar", bean.getPelicula().getTitulo());

        bean.setId(2L);
        assertEquals("Batman", bean.getPelicula().getTitulo());
    }

    @Test
    void cargarVariasVecesConMismoIdDebeRetornarMismaPelicula() {
        Movie movie = new Movie();
        movie.setTitulo("Inception");
        when(movieDAO.findById(1L)).thenReturn(movie);

        bean.setId(1L);
        bean.cargar();
        bean.cargar();

        assertEquals("Inception", bean.getPelicula().getTitulo());
        verify(movieDAO, atLeastOnce()).findById(1L);
    }

    @Test
    void getPeliculaDebeRetornarLaMismaInstancia() {
        Movie movie = new Movie();
        movie.setTitulo("Shrek");
        when(movieDAO.findById(7L)).thenReturn(movie);

        bean.setId(7L);

        assertSame(movie, bean.getPelicula());
    }

    @Test
    void setIdConCeroDebeIntentarCargar() {
        when(movieDAO.findById(0L)).thenReturn(null);
        bean.setId(0L);
        assertEquals(0L, bean.getId());
        assertNull(bean.getPelicula());
    }

// --- Constructor vacío ---
    @Test
    void constructorVacioDebeCrearInstanciaNoNull() {
        MostrarPeliBean b = new MostrarPeliBean();
        assertNotNull(b);
    }

    @Test
    void constructorVacioDebeInicializarIdEnNull() {
        MostrarPeliBean b = new MostrarPeliBean();
        assertNull(b.getId());
    }

    @Test
    void constructorVacioDebeInicializarPeliculaEnNull() {
        MostrarPeliBean b = new MostrarPeliBean();
        assertNull(b.getPelicula());
    }
}
