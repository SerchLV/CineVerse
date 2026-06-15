package controlador;

import dao.MovieDAO;
import dao.UserMovieDAO;
import modelo.Movie;
import modelo.UserMovie;
import modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserMovieBeanTest {

    @Mock
    private UserMovieDAO userMovieDAO;

    @Mock
    private MovieDAO movieDAO;

    @Mock
    private SesionBean sesionBean;

    private UserMovieBean bean;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        bean = new UserMovieBean(userMovieDAO, movieDAO, sesionBean);
        usuario = new Usuario();
        usuario.setUsername("testuser");

        try {
            java.lang.reflect.Field idField
                    = Usuario.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(usuario, 1L);
        } catch (Exception e) {
            fail("No se pudo setear el id del usuario");
        }

        when(sesionBean.getUsuario()).thenReturn(usuario);
    }

    @Test
    void marcarFavoritaDebeCrearNuevoRegistroCuandoNoExiste() {
        Movie movie = new Movie();
        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 1L)).thenReturn(null);
        when(movieDAO.findById(1L)).thenReturn(movie);

        bean.marcarFavorita(1L);

        verify(userMovieDAO).saveOrUpdate(any(UserMovie.class));
    }

    @Test
    void marcarFavoritaDebeToggleEnRegistroExistente() {
        UserMovie existing = new UserMovie();
        existing.setFavorita(false);

        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 1L)).thenReturn(existing);

        bean.marcarFavorita(1L);

        assertTrue(existing.isFavorita());
        verify(userMovieDAO).saveOrUpdate(existing);
    }

    @Test
    void marcarVistaDebeCrearNuevoRegistroCuandoNoExiste() {
        Movie movie = new Movie();
        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 2L)).thenReturn(null);
        when(movieDAO.findById(2L)).thenReturn(movie);

        bean.marcarVista(2L);

        verify(userMovieDAO).saveOrUpdate(any(UserMovie.class));
    }

    @Test
    void marcarVistaDebeToggleEnRegistroExistente() {
        UserMovie existing = new UserMovie();
        existing.setVista(false);

        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 2L)).thenReturn(existing);

        bean.marcarVista(2L);

        assertTrue(existing.isVista());
        verify(userMovieDAO).saveOrUpdate(existing);
    }

    @Test
    void marcarLikeDebeSetLikeTrueYDislikeFalse() {
        UserMovie existing = new UserMovie();
        existing.setDisliked(true);

        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 3L)).thenReturn(existing);

        bean.marcarLike(3L);

        assertTrue(existing.isLiked());
        assertFalse(existing.isDisliked());
        verify(userMovieDAO).saveOrUpdate(existing);
    }

    @Test
    void marcarDislikeDebeSetDislikeTrueYLikeFalse() {
        UserMovie existing = new UserMovie();
        existing.setLiked(true);

        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 4L)).thenReturn(existing);

        bean.marcarDislike(4L);

        assertTrue(existing.isDisliked());
        assertFalse(existing.isLiked());
        verify(userMovieDAO).saveOrUpdate(existing);
    }

    @Test
    void marcarWatchlistDebeToggleEnRegistroExistente() {
        UserMovie existing = new UserMovie();
        existing.setWatchlist(false);

        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 5L)).thenReturn(existing);

        bean.marcarWatchlist(5L);

        assertTrue(existing.isWatchlist());
        verify(userMovieDAO).saveOrUpdate(existing);
    }

    @Test
    void marcarWatchlistDebeCrearNuevoRegistroCuandoNoExiste() {
        Movie movie = new Movie();
        when(userMovieDAO.encontrarPorUsuarioYPelicula(1L, 5L)).thenReturn(null);
        when(movieDAO.findById(5L)).thenReturn(movie);

        bean.marcarWatchlist(5L);

        verify(userMovieDAO).saveOrUpdate(any(UserMovie.class));
    }
}
