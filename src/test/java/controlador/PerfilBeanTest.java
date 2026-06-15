package controlador;

import dao.UserMovieDAO;
import modelo.UserMovie;
import modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PerfilBeanTest {

    @Mock
    private UserMovieDAO userMovieDAO;

    @Mock
    private SesionBean sesionBean;

    private PerfilBean perfilBean;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();

        try {
            java.lang.reflect.Field idField
                    = Usuario.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(usuario, 1L);
        } catch (Exception e) {
            fail("No se pudo setear el id");
        }

        when(sesionBean.getUsuario()).thenReturn(usuario);
        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Collections.emptyList());

        perfilBean = new PerfilBean(userMovieDAO, sesionBean);
        perfilBean.init();
    }

    @Test
    void initDebeCargarFavoritas() {
        UserMovie um = new UserMovie();
        um.setFavorita(true);

        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Arrays.asList(um));
        perfilBean.init();

        assertEquals(1, perfilBean.getFavoritas().size());
    }

    @Test
    void initDebeCargarLikes() {
        UserMovie um = new UserMovie();
        um.setLiked(true);

        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Arrays.asList(um));
        perfilBean.init();

        assertEquals(1, perfilBean.getLikes().size());
    }

    @Test
    void initDebeCargarDislikes() {
        UserMovie um = new UserMovie();
        um.setDisliked(true);

        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Arrays.asList(um));
        perfilBean.init();

        assertEquals(1, perfilBean.getDislikes().size());
    }

    @Test
    void initDebeCargarVistas() {
        UserMovie um = new UserMovie();
        um.setVista(true);

        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Arrays.asList(um));
        perfilBean.init();

        assertEquals(1, perfilBean.getVistas().size());
    }

    @Test
    void initDebeCargarWatchlist() {
        UserMovie um = new UserMovie();
        um.setWatchlist(true);

        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Arrays.asList(um));
        perfilBean.init();

        assertEquals(1, perfilBean.getWatchlist().size());
    }

    @Test
    void listasDebenEstarVaciasCuandoNoHayRegistros() {
        assertTrue(perfilBean.getFavoritas().isEmpty());
        assertTrue(perfilBean.getLikes().isEmpty());
        assertTrue(perfilBean.getDislikes().isEmpty());
        assertTrue(perfilBean.getVistas().isEmpty());
        assertTrue(perfilBean.getWatchlist().isEmpty());
    }

    @Test
    void unRegistroConTodoTrueDebeAgregarseATodas() {
        UserMovie um = new UserMovie();
        um.setFavorita(true);
        um.setLiked(true);
        um.setDisliked(true);
        um.setVista(true);
        um.setWatchlist(true);

        when(userMovieDAO.obtenerPorUsuario(1L)).thenReturn(Arrays.asList(um));
        perfilBean.init();

        assertEquals(1, perfilBean.getFavoritas().size());
        assertEquals(1, perfilBean.getLikes().size());
        assertEquals(1, perfilBean.getDislikes().size());
        assertEquals(1, perfilBean.getVistas().size());
        assertEquals(1, perfilBean.getWatchlist().size());
    }

    @Test
    void multipleRegistrosDebenFiltrarseCorrecto() {
        UserMovie fav = new UserMovie();
        fav.setFavorita(true);

        UserMovie vista = new UserMovie();
        vista.setVista(true);

        UserMovie like = new UserMovie();
        like.setLiked(true);

        when(userMovieDAO.obtenerPorUsuario(1L))
                .thenReturn(Arrays.asList(fav, vista, like));
        perfilBean.init();

        assertEquals(1, perfilBean.getFavoritas().size());
        assertEquals(1, perfilBean.getVistas().size());
        assertEquals(1, perfilBean.getLikes().size());
        assertEquals(0, perfilBean.getDislikes().size());
        assertEquals(0, perfilBean.getWatchlist().size());
    }
}
