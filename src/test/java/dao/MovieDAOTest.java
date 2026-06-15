package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import modelo.Movie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MovieDAOTest {

    @Mock
    private EntityManager em;

    @Mock
    private EntityTransaction transaction;

    private MovieDAO dao;

    @BeforeEach
    void setUp() {
        dao = new MovieDAO(em);
    }

    @Test
    void saveDebePersistitPelicula() {
        Movie movie = new Movie();
        movie.setTitulo("El Conjuro");

        when(em.getTransaction()).thenReturn(transaction);

        dao.save(movie);

        verify(em).persist(movie);
        verify(transaction).begin();
        verify(transaction).commit();
    }

    @Test
    void findAllDebeRetornarListaDePeliculas() {
        TypedQuery<Movie> query = mock(TypedQuery.class);

        List<Movie> peliculas = Arrays.asList(new Movie(), new Movie());

        when(em.createQuery("SELECT m FROM Movie m", Movie.class))
                .thenReturn(query);
        when(query.getResultList()).thenReturn(peliculas);

        List<Movie> resultado = dao.findAll();

        assertEquals(2, resultado.size());
        verify(query).getResultList();
    }

    @Test
    void findByIdDebeRetornarPeliculaCuandoExiste() {
        Movie movie = new Movie();
        movie.setTitulo("Shrek");

        when(em.find(Movie.class, 1L)).thenReturn(movie);

        Movie resultado = dao.findById(1L);

        assertNotNull(resultado);
        assertEquals("Shrek", resultado.getTitulo());
    }

    @Test
    void findByIdDebeRetornarNullCuandoNoExiste() {
        when(em.find(Movie.class, 99L)).thenReturn(null);

        Movie resultado = dao.findById(99L);

        assertNull(resultado);
    }

    @Test
    void deleteDebeEliminarPeliculaCuandoExiste() {
        Movie movie = new Movie();

        when(em.getTransaction()).thenReturn(transaction);
        when(em.find(Movie.class, 1L)).thenReturn(movie);

        dao.delete(1L);

        verify(em).remove(movie);
        verify(transaction).commit();
    }

    @Test
    void deleteNoDebeEliminarCuandoNoExiste() {
        when(em.getTransaction()).thenReturn(transaction);
        when(em.find(Movie.class, 99L)).thenReturn(null);

        dao.delete(99L);

        verify(em, never()).remove(any());
    }

    @Test
    void updateDebeMergearPelicula() {
        Movie movie = new Movie();
        movie.setTitulo("Batman");

        when(em.getTransaction()).thenReturn(transaction);

        dao.update(movie);

        verify(em).merge(movie);
        verify(transaction).commit();
    }

    @Test
    void buscarPorTituloDebeRetornarResultados() {
        TypedQuery<Movie> query = mock(TypedQuery.class);
        List<Movie> peliculas = Arrays.asList(new Movie());

        when(em.createQuery(anyString(), eq(Movie.class))).thenReturn(query);
        when(query.setParameter(eq("titulo"), any())).thenReturn(query);
        when(query.getResultList()).thenReturn(peliculas);

        List<Movie> resultado = dao.buscarPorTitulo("conjuro");

        assertEquals(1, resultado.size());
    }

    @Test
    void buscarPorGeneroDebeRetornarResultados() {
        TypedQuery<Movie> query = mock(TypedQuery.class);
        List<Movie> peliculas = Arrays.asList(new Movie(), new Movie());

        when(em.createQuery(anyString(), eq(Movie.class))).thenReturn(query);
        when(query.setParameter(eq("genero"), any())).thenReturn(query);
        when(query.getResultList()).thenReturn(peliculas);

        List<Movie> resultado = dao.buscarPorGenero("Terror");

        assertEquals(2, resultado.size());
    }
}
