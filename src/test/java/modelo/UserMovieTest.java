package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserMovieTest {

    private UserMovie userMovie;
    private Usuario usuario;
    private Movie pelicula;

    @BeforeEach
    void setUp() {
        userMovie = new UserMovie();
        usuario = new Usuario();
        pelicula = new Movie();
    }

    @Test
    void setGetUsuarioDebeGuardarValor() {
        usuario.setUsername("testuser");
        userMovie.setUsuario(usuario);
        assertEquals("testuser", userMovie.getUsuario().getUsername());
    }

    @Test
    void setGetPeliculaDebeGuardarValor() {
        pelicula.setTitulo("El Conjuro");
        userMovie.setPelicula(pelicula);
        assertEquals("El Conjuro", userMovie.getPelicula().getTitulo());
    }

    @Test
    void vistaDebeSerFalsePorDefecto() {
        assertFalse(userMovie.isVista());
    }

    @Test
    void setVistaDebeActualizarValor() {
        userMovie.setVista(true);
        assertTrue(userMovie.isVista());
    }

    @Test
    void favoritaDebeSerFalsePorDefecto() {
        assertFalse(userMovie.isFavorita());
    }

    @Test
    void setFavoritaDebeActualizarValor() {
        userMovie.setFavorita(true);
        assertTrue(userMovie.isFavorita());
    }

    @Test
    void likedDebeSerFalsePorDefecto() {
        assertFalse(userMovie.isLiked());
    }

    @Test
    void setLikedDebeActualizarValor() {
        userMovie.setLiked(true);
        assertTrue(userMovie.isLiked());
    }

    @Test
    void dislikedDebeSerFalsePorDefecto() {
        assertFalse(userMovie.isDisliked());
    }

    @Test
    void setDislikedDebeActualizarValor() {
        userMovie.setDisliked(true);
        assertTrue(userMovie.isDisliked());
    }

    @Test
    void watchlistDebeSerFalsePorDefecto() {
        assertFalse(userMovie.isWatchlist());
    }

    @Test
    void setWatchlistDebeActualizarValor() {
        userMovie.setWatchlist(true);
        assertTrue(userMovie.isWatchlist());
    }

    @Test
    void idDebeSerNullAlCrear() {
        assertNull(userMovie.getId());
    }

    @Test
    void likedYDislikedNoPuedenSerAmbosTrueALaVez() {
        userMovie.setLiked(true);
        userMovie.setDisliked(false);
        assertTrue(userMovie.isLiked());
        assertFalse(userMovie.isDisliked());
    }

    @Test
    void toggleVistaDebeAlternarValor() {
        assertFalse(userMovie.isVista());
        userMovie.setVista(!userMovie.isVista());
        assertTrue(userMovie.isVista());
        userMovie.setVista(!userMovie.isVista());
        assertFalse(userMovie.isVista());
    }

    @Test
    void toggleFavoritaDebeAlternarValor() {
        assertFalse(userMovie.isFavorita());
        userMovie.setFavorita(!userMovie.isFavorita());
        assertTrue(userMovie.isFavorita());
    }

    @Test
    void toggleWatchlistDebeAlternarValor() {
        assertFalse(userMovie.isWatchlist());
        userMovie.setWatchlist(!userMovie.isWatchlist());
        assertTrue(userMovie.isWatchlist());
    }
}
