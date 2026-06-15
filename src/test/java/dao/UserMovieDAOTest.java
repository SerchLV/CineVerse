package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.Movie;
import modelo.UserMovie;
import modelo.Usuario;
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
public class UserMovieDAOTest {

    @Mock
    private EntityManager em;

    @Mock
    private EntityTransaction transaction;

    private UserMovieDAO dao;

    @BeforeEach
    void setUp() {
        dao = new UserMovieDAO(em);
    }

    @Test
    void saveOrUpdateDebePersistirCuandoEsNuevo() {
        UserMovie userMovie = new UserMovie();
        // id es null = nuevo registro

        when(em.getTransaction()).thenReturn(transaction);

        dao.saveOrUpdate(userMovie);

        verify(em).persist(userMovie);
        verify(transaction).begin();
        verify(transaction).commit();
    }

    @Test
    void saveOrUpdateDebeMergearCuandoYaExiste() {
        UserMovie userMovie = new UserMovie();
        // Simulamos que tiene id seteado
        Usuario u = new Usuario();
        Movie p = new Movie();
        userMovie.setUsuario(u);
        userMovie.setPelicula(p);

        // Hack para simular id no null usando reflection
        try {
            java.lang.reflect.Field idField
                    = UserMovie.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(userMovie, 5L);
        } catch (Exception e) {
            fail("No se pudo setear el id");
        }

        when(em.getTransaction()).thenReturn(transaction);

        dao.saveOrUpdate(userMovie);

        verify(em).merge(userMovie);
        verify(transaction).commit();
    }

    @Test
    void saveDebeLlamarSaveOrUpdate() {
        UserMovie userMovie = new UserMovie();
        when(em.getTransaction()).thenReturn(transaction);

        dao.save(userMovie);

        verify(em).persist(userMovie);
    }

    @Test
    void encontrarPorUsuarioYPeliculaDebeRetornarResultadoCuandoExiste() {
        TypedQuery<UserMovie> query = mock(TypedQuery.class);
        UserMovie userMovie = new UserMovie();

        when(em.createQuery(anyString(), eq(UserMovie.class))).thenReturn(query);
        when(query.setParameter(eq("uid"), any())).thenReturn(query);
        when(query.setParameter(eq("pid"), any())).thenReturn(query);
        when(query.getSingleResult()).thenReturn(userMovie);

        UserMovie resultado = dao.encontrarPorUsuarioYPelicula(1L, 1L);

        assertNotNull(resultado);
    }

    @Test
    void encontrarPorUsuarioYPeliculaDebeRetornarNullCuandoNoExiste() {
        TypedQuery<UserMovie> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(UserMovie.class))).thenReturn(query);
        when(query.setParameter(eq("uid"), any())).thenReturn(query);
        when(query.setParameter(eq("pid"), any())).thenReturn(query);
        when(query.getSingleResult()).thenThrow(new NoResultException());

        UserMovie resultado = dao.encontrarPorUsuarioYPelicula(1L, 99L);

        assertNull(resultado);
    }

    @Test
    void obtenerPorUsuarioDebeRetornarLista() {
        TypedQuery<UserMovie> query = mock(TypedQuery.class);
        List<UserMovie> lista = Arrays.asList(new UserMovie(), new UserMovie());

        when(em.createQuery(anyString(), eq(UserMovie.class))).thenReturn(query);
        when(query.setParameter(eq("id"), any())).thenReturn(query);
        when(query.getResultList()).thenReturn(lista);

        List<UserMovie> resultado = dao.obtenerPorUsuario(1L);

        assertEquals(2, resultado.size());
    }

    @Test
    void obtenerPorUsuarioDebeRetornarListaVaciaCuandoNoTieneRegistros() {
        TypedQuery<UserMovie> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(UserMovie.class))).thenReturn(query);
        when(query.setParameter(eq("id"), any())).thenReturn(query);
        when(query.getResultList()).thenReturn(Arrays.asList());

        List<UserMovie> resultado = dao.obtenerPorUsuario(99L);

        assertTrue(resultado.isEmpty());
    }
}
