package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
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
public class LoginDAOTest {

    @Mock
    private EntityManager em;

    private LoginDAO dao;

    @BeforeEach
    void setUp() {
        dao = new LoginDAO(em);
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
        when(query.getSingleResult()).thenThrow(new NoResultException());

        Usuario resultado = dao.buscarPorUsername("noexiste");

        assertNull(resultado);
    }

    @Test
    void buscarPorUsernameDebeRetornarNullCuandoHayExcepcion() {
        TypedQuery<Usuario> query = mock(TypedQuery.class);

        when(em.createQuery(anyString(), eq(Usuario.class))).thenReturn(query);
        when(query.setParameter(eq("username"), any())).thenReturn(query);
        when(query.getSingleResult()).thenThrow(new RuntimeException("Error inesperado"));

        Usuario resultado = dao.buscarPorUsername("error");

        assertNull(resultado);
    }
}
