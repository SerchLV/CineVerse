package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioDAOTest {

    @Mock
    private EntityManager em;

    @Mock
    private EntityTransaction transaction;

    private UsuarioDAO dao;

    @BeforeEach
    void setUp() {
        dao = new UsuarioDAO(em);
    }

    @Test
    void saveDebePersistirUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUsername("testuser");

        when(em.getTransaction()).thenReturn(transaction);

        dao.save(usuario);

        verify(em).persist(usuario);
        verify(transaction).begin();
        verify(transaction).commit();
    }

    @Test
    void findByIdDebeRetornarUsuarioCuandoExiste() {
        Usuario usuario = new Usuario();
        usuario.setUsername("queso");

        when(em.find(Usuario.class, 1L)).thenReturn(usuario);

        Usuario resultado = dao.findById(1L);

        assertNotNull(resultado);
        assertEquals("queso", resultado.getUsername());
    }

    @Test
    void findByIdDebeRetornarNullCuandoNoExiste() {
        when(em.find(Usuario.class, 99L)).thenReturn(null);

        Usuario resultado = dao.findById(99L);

        assertNull(resultado);
    }

    @Test
    void buscarPorUsernameDebeRetornarUsuarioCuandoExiste() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("username"), any())).thenReturn(query);
        when(query.getSingleResult()).thenReturn(usuario);

        Usuario resultado = dao.buscarPorUsername("admin");

        assertNotNull(resultado);
        assertEquals("admin", resultado.getUsername());
    }

    @Test
    void buscarPorUsernameDebeRetornarNullCuandoNoExiste() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("username"), any())).thenReturn(query);
        when(query.getSingleResult())
                .thenThrow(new jakarta.persistence.NoResultException());

        Usuario resultado = dao.buscarPorUsername("noexiste");

        assertNull(resultado);
    }

    @Test
    void buscarPorEmailDebeRetornarUsuarioCuandoExiste() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);
        Usuario usuario = new Usuario();
        usuario.setEmail("admin@test.com");

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("email"), any())).thenReturn(query);
        when(query.getSingleResult()).thenReturn(usuario);

        Usuario resultado = dao.buscarPorEmail("admin@test.com");

        assertNotNull(resultado);
        assertEquals("admin@test.com", resultado.getEmail());
    }

    @Test
    void buscarPorEmailDebeRetornarNullCuandoNoExiste() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("email"), any())).thenReturn(query);
        when(query.getSingleResult())
                .thenThrow(new jakarta.persistence.NoResultException());

        Usuario resultado = dao.buscarPorEmail("noexiste@test.com");

        assertNull(resultado);
    }

    @Test
    void buscarPorUsernameDebeRetornarNullCuandoHayExcepcionGenerica() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("username"), any())).thenReturn(query);
        when(query.getSingleResult())
                .thenThrow(new RuntimeException("Error inesperado"));

        Usuario resultado = dao.buscarPorUsername("error");

        assertNull(resultado);
    }

    @Test
    void buscarPorEmailDebeRetornarNullCuandoHayExcepcionGenerica() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("email"), any())).thenReturn(query);
        when(query.getSingleResult())
                .thenThrow(new RuntimeException("Error inesperado"));

        Usuario resultado = dao.buscarPorEmail("error@test.com");

        assertNull(resultado);
    }
}
