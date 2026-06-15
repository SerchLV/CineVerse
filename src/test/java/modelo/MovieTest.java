package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovieTest {

    private Movie movie;

    @BeforeEach
    void setUp() {
        movie = new Movie();
    }

    @Test
    void testSetAndGetTitulo() {
        movie.setTitulo("Inception");
        assertEquals("Inception", movie.getTitulo());
    }

    @Test
    void testSetAndGetGenero() {
        movie.setGenero("Ciencia Ficción");
        assertEquals("Ciencia Ficción", movie.getGenero());
    }

    @Test
    void testSetAndGetDirector() {
        movie.setDirector("Christopher Nolan");
        assertEquals("Christopher Nolan", movie.getDirector());
    }

    @Test
    void testSetAndGetAnio() {
        movie.setAnio(2010);
        assertEquals(2010, movie.getAnio());
    }

    @Test
    void testSetAndGetActores() {
        movie.setActores("Leonardo DiCaprio");
        assertEquals("Leonardo DiCaprio", movie.getActores());
    }

    @Test
    void testSetAndGetTrailerUrl() {
        movie.setTrailerUrl("https://www.youtube.com/watch?v=abc123");
        assertEquals("https://www.youtube.com/watch?v=abc123", movie.getTrailerUrl());
    }

    @Test
    void testSetAndGetImagenUrl() {
        movie.setImagenUrl("https://img.com/poster.jpg");
        assertEquals("https://img.com/poster.jpg", movie.getImagenUrl());
    }

    @Test
    void testSetAndGetDescripcion() {
        movie.setDescripcion("Un sueño dentro de un sueño.");
        assertEquals("Un sueño dentro de un sueño.", movie.getDescripcion());
    }

    @Test
    void testGetIdEsNullPorDefecto() {
        assertNull(movie.getId());
    }

    @Test
    void testGetTrailerEmbedUrl_yaEsEmbed() {
        movie.setTrailerUrl("https://www.youtube.com/embed/abc123");
        assertEquals("https://www.youtube.com/embed/abc123", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_watchUrl() {
        movie.setTrailerUrl("https://www.youtube.com/watch?v=abc123");
        assertEquals("https://www.youtube.com/embed/abc123", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_watchUrlConParametrosExtra() {
        movie.setTrailerUrl("https://www.youtube.com/watch?v=abc123&t=30s");
        assertEquals("https://www.youtube.com/embed/abc123", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_youtuBe() {
        movie.setTrailerUrl("https://youtu.be/abc123");
        assertEquals("https://www.youtube.com/embed/abc123", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_youtuBeConQuery() {
        movie.setTrailerUrl("https://youtu.be/abc123?t=10");
        assertEquals("https://www.youtube.com/embed/abc123", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_urlDesconocida() {
        movie.setTrailerUrl("https://vimeo.com/123456");
        assertEquals("https://vimeo.com/123456", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_nulo() {
        movie.setTrailerUrl(null);
        assertEquals("", movie.getTrailerEmbedUrl());
    }

    @Test
    void testGetTrailerEmbedUrl_vacio() {
        movie.setTrailerUrl("");
        assertEquals("", movie.getTrailerEmbedUrl());
    }

    @Test
    void testSetAndGetUsuarios() {
        movie.setUsuarios(null);
        assertNull(movie.getUsuarios());
    }
}
