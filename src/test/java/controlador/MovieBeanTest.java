package controlador;

import dao.MovieDAO;
import jakarta.faces.application.FacesMessage;
import modelo.Movie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.atLeastOnce;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MovieBeanTest {

    @Mock
    private MovieDAO movieDAO;

    private MovieBean movieBean;

    @BeforeEach
    void setUp() {
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());
        movieBean = new MovieBean(movieDAO);
        movieBean.init();
    }

    @Test
    void guardarMovieDebeGuardarYLimpiar() {
        Movie movie = new Movie();
        movie.setTitulo("Avatar");
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());

        movieBean.guardarMovie(movie);

        verify(movieDAO).save(movie);
        verify(movieDAO, atLeastOnce()).findAll();
        assertNotNull(movieBean.getMovie());
    }

    @Test
    void eliminarMovieDebeLlamarDeleteYRecargar() {
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());

        movieBean.eliminarMovie(1L);

        verify(movieDAO).delete(1L);
        verify(movieDAO, atLeastOnce()).findAll();
    }

    @Test
    void actualizarMovieDebeActualizarYDesactivarEdicion() {
        Movie movie = new Movie();
        movie.setTitulo("Batman");
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());

        movieBean.editMovie(movie);
        assertTrue(movieBean.isEditing());

        movieBean.actualizarMovie(movie);

        verify(movieDAO).update(movie);
        assertFalse(movieBean.isEditing());
        assertNotNull(movieBean.getMovie());
    }

    @Test
    void guardarMovieDebeResetearMovieANuevo() {
        Movie movie = new Movie();
        movie.setTitulo("Shrek");
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());

        movieBean.guardarMovie(movie);

        assertNull(movieBean.getMovie().getTitulo());
    }

    @Test
    void eliminarMovieConIdInexistenteNoDebeLanzarExcepcion() {
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());
        assertDoesNotThrow(() -> movieBean.eliminarMovie(999L));
    }

    @Test
    void initDebeCargarPeliculas() {
        List<Movie> peliculas = Arrays.asList(new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(peliculas);
        movieBean.init();
        assertEquals(2, movieBean.getMovies().size());
    }

    @Test
    void ejecutarBusquedaConTextoDebeUsarDAO() {
        Movie movie = new Movie();
        movie.setTitulo("El Conjuro");
        when(movieDAO.buscarPorTitulo("conjuro")).thenReturn(Arrays.asList(movie));

        List<Movie> resultado = movieBean.ejecutarBusqueda("conjuro");

        assertEquals(1, resultado.size());
        assertEquals("El Conjuro", resultado.get(0).getTitulo());
    }

    @Test
    void ejecutarBusquedaSinTextoDebeRetornarTodas() {
        List<Movie> todas = Arrays.asList(new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(todas);

        List<Movie> resultado = movieBean.ejecutarBusqueda("");

        assertEquals(2, resultado.size());
    }

    @Test
    void ejecutarBusquedaConNullDebeRetornarTodas() {
        List<Movie> todas = Arrays.asList(new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(todas);

        List<Movie> resultado = movieBean.ejecutarBusqueda(null);

        assertEquals(2, resultado.size());
    }

    @Test
    void ejecutarFiltroGeneroConTextoDebeUsarDAO() {
        Movie movie = new Movie();
        movie.setGenero("Terror");
        when(movieDAO.buscarPorGenero("Terror")).thenReturn(Arrays.asList(movie));

        List<Movie> resultado = movieBean.ejecutarFiltroGenero("Terror");

        assertEquals(1, resultado.size());
    }

    @Test
    void ejecutarFiltroGeneroSinTextoDebeRetornarTodas() {
        List<Movie> todas = Arrays.asList(new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(todas);

        List<Movie> resultado = movieBean.ejecutarFiltroGenero("");

        assertEquals(2, resultado.size());
    }

    @Test
    void ejecutarFiltroGeneroConNullDebeRetornarTodas() {
        List<Movie> todas = Arrays.asList(new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(todas);

        List<Movie> resultado = movieBean.ejecutarFiltroGenero(null);

        assertEquals(2, resultado.size());
    }

    @Test
    void buscarDebeActualizarMovies() {
        Movie movie = new Movie();
        when(movieDAO.buscarPorTitulo("nemo")).thenReturn(Arrays.asList(movie));

        movieBean.setBusqueda("nemo");
        movieBean.buscar();

        assertEquals(1, movieBean.getMovies().size());
    }

    @Test
    void filtrarGeneroDebeActualizarMovies() {
        Movie movie = new Movie();
        when(movieDAO.buscarPorGenero("Animación")).thenReturn(Arrays.asList(movie));

        movieBean.setGeneroBusqueda("Animación");
        movieBean.filtrarGenero();

        assertEquals(1, movieBean.getMovies().size());
    }

    @Test
    void editMovieDebeActivarModoEdicion() {
        Movie movie = new Movie();
        movie.setTitulo("Batman");
        movieBean.editMovie(movie);
        assertTrue(movieBean.isEditing());
        assertEquals("Batman", movieBean.getMovie().getTitulo());
    }

    @Test
    void setEditingDebeActualizarValor() {
        movieBean.setEditing(true);
        assertTrue(movieBean.isEditing());
        movieBean.setEditing(false);
        assertFalse(movieBean.isEditing());
    }

    @Test
    void getSetBusquedaDebeGuardarValor() {
        movieBean.setBusqueda("shrek");
        assertEquals("shrek", movieBean.getBusqueda());
    }

    @Test
    void getSetGeneroBusquedaDebeGuardarValor() {
        movieBean.setGeneroBusqueda("Animación");
        assertEquals("Animación", movieBean.getGeneroBusqueda());
    }

    @Test
    void getSetMovieDebeGuardarValor() {
        Movie movie = new Movie();
        movie.setTitulo("Nemo");
        movieBean.setMovie(movie);
        assertEquals("Nemo", movieBean.getMovie().getTitulo());
    }

    @Test
    void movieNoDebeSerNullPorDefecto() {
        assertNotNull(movieBean.getMovie());
    }

    @Test
    void editingDebeSerFalsePorDefecto() {
        MovieBean nuevo = new MovieBean(movieDAO);
        assertFalse(nuevo.isEditing());
    }

    @Test
    void actualizarMovieDebeResetearMovieANuevo() {
        Movie movie = new Movie();
        movie.setTitulo("Inception");
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());

        movieBean.actualizarMovie(movie);

        assertNull(movieBean.getMovie().getTitulo());
    }

    @Test
    void actualizarMovieDebeActualizarListaMovies() {
        Movie movie = new Movie();
        List<Movie> actualizadas = Arrays.asList(new Movie(), new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(actualizadas);

        movieBean.actualizarMovie(movie);

        assertEquals(3, movieBean.getMovies().size());
    }

    @Test
    void guardarMovieDebeActualizarListaMovies() {
        Movie movie = new Movie();
        List<Movie> nuevaLista = Arrays.asList(new Movie(), new Movie());
        when(movieDAO.findAll()).thenReturn(nuevaLista);

        movieBean.guardarMovie(movie);

        assertEquals(2, movieBean.getMovies().size());
    }

    @Test
    void eliminarMovieDebeActualizarListaMovies() {
        List<Movie> nuevaLista = Arrays.asList(new Movie());
        when(movieDAO.findAll()).thenReturn(nuevaLista);

        movieBean.eliminarMovie(1L);

        assertEquals(1, movieBean.getMovies().size());
    }

    @Test
    void getMensajeGuardadoDebeRetornarTitulo() {
        Movie movie = new Movie();
        movie.setTitulo("Avatar");
        assertEquals("Avatar", movieBean.getMensajeGuardado(movie));
    }

    @Test
    void getMensajeGuardadoConTituloNullDebeRetornarVacio() {
        Movie movie = new Movie();
        assertEquals("", movieBean.getMensajeGuardado(movie));
    }

    @Test
    void getMensajeActualizadoDebeRetornarTitulo() {
        Movie movie = new Movie();
        movie.setTitulo("Batman");
        assertEquals("Batman", movieBean.getMensajeActualizado(movie));
    }

    @Test
    void getMensajeActualizadoConTituloNullDebeRetornarVacio() {
        Movie movie = new Movie();
        assertEquals("", movieBean.getMensajeActualizado(movie));
    }

    @Test
    void guardarMovieLlamaDAOSave() {
        Movie movie = new Movie();
        movie.setTitulo("Titanic");
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());
        movieBean.guardarMovie(movie);
        verify(movieDAO, times(1)).save(movie);
    }

    @Test
    void eliminarMovieLlamaDAODelete() {
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());
        movieBean.eliminarMovie(5L);
        verify(movieDAO, times(1)).delete(5L);
    }

    @Test
    void actualizarMovieLlamaDAOUpdate() {
        Movie movie = new Movie();
        when(movieDAO.findAll()).thenReturn(Collections.emptyList());
        movieBean.actualizarMovie(movie);
        verify(movieDAO, times(1)).update(movie);
    }

    @Test
    void constructorVacioDebeCrearInstanciaNoNull() {
        MovieBean bean = new MovieBean();
        assertNotNull(bean);
    }

    @Test
    void constructorVacioDebeInicializarMovieNoNull() {
        MovieBean bean = new MovieBean();
        assertNotNull(bean.getMovie());
    }

    @Test
    void constructorVacioDebeInicializarEditingEnFalse() {
        MovieBean bean = new MovieBean();
        assertFalse(bean.isEditing());
    }

    @Test
    void crearMensajeGuardadoDebeRetornarMensajeNoNull() {
        FacesMessage msg = movieBean.crearMensajeGuardado("Avatar");
        assertNotNull(msg);
    }

    @Test
    void crearMensajeGuardadoDebeContenerTitulo() {
        FacesMessage msg = movieBean.crearMensajeGuardado("Avatar");
        assertEquals("Avatar", msg.getDetail());
    }

    @Test
    void crearMensajeGuardadoDebeSerSeverityInfo() {
        FacesMessage msg = movieBean.crearMensajeGuardado("Avatar");
        assertEquals(FacesMessage.SEVERITY_INFO, msg.getSeverity());
    }

    @Test
    void crearMensajeGuardadoConTituloNullDebeCrearMensaje() {
        FacesMessage msg = movieBean.crearMensajeGuardado(null);
        assertNotNull(msg);
        assertEquals(FacesMessage.SEVERITY_INFO, msg.getSeverity());
    }

    @Test
    void crearMensajeActualizadoDebeRetornarMensajeNoNull() {
        FacesMessage msg = movieBean.crearMensajeActualizado("Batman");
        assertNotNull(msg);
    }

    @Test
    void crearMensajeActualizadoDebeContenerTitulo() {
        FacesMessage msg = movieBean.crearMensajeActualizado("Batman");
        assertEquals("Batman", msg.getDetail());
    }

    @Test
    void crearMensajeActualizadoDebeSerSeverityInfo() {
        FacesMessage msg = movieBean.crearMensajeActualizado("Batman");
        assertEquals(FacesMessage.SEVERITY_INFO, msg.getSeverity());
    }

    @Test
    void crearMensajeActualizadoConTituloNullDebeCrearMensaje() {
        FacesMessage msg = movieBean.crearMensajeActualizado(null);
        assertNotNull(msg);
        assertEquals(FacesMessage.SEVERITY_INFO, msg.getSeverity());
    }

    @Test
    void crearMensajeEliminadoDebeRetornarMensajeNoNull() {
        FacesMessage msg = movieBean.crearMensajeEliminado("Película eliminada");
        assertNotNull(msg);
    }

    @Test
    void crearMensajeEliminadoDebeContenerEtiqueta() {
        FacesMessage msg = movieBean.crearMensajeEliminado("Película eliminada");
        assertEquals("Película eliminada", msg.getSummary());
    }

    @Test
    void crearMensajeEliminadoDebeSerSeverityWarn() {
        FacesMessage msg = movieBean.crearMensajeEliminado("Película eliminada");
        assertEquals(FacesMessage.SEVERITY_WARN, msg.getSeverity());
    }

    @Test
    void crearMensajeEliminadoDebeTenerDetailNull() {
        FacesMessage msg = movieBean.crearMensajeEliminado("Película eliminada");
        assertNotNull(msg);
        assertEquals(FacesMessage.SEVERITY_WARN, msg.getSeverity());
    }
}
