package modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
    }

    @Test
    void testSetAndGetUsername() {
        usuario.setUsername("juanito99");
        assertEquals("juanito99", usuario.getUsername());
    }

    @Test
    void testSetAndGetEmail() {
        usuario.setEmail("juan@correo.com");
        assertEquals("juan@correo.com", usuario.getEmail());
    }

    @Test
    void testSetAndGetPassword() {
        usuario.setPassword("secreto123");
        assertEquals("secreto123", usuario.getPassword());
    }

    @Test
    void testSetAndGetRole() {
        usuario.setRole("ADMIN");
        assertEquals("ADMIN", usuario.getRole());
    }

    @Test
    void testGetIdEsNullPorDefecto() {
        assertNull(usuario.getId());
    }

    @Test
    void testSetAndGetPeliculas() {
        usuario.setPeliculas(null);
        assertNull(usuario.getPeliculas());
    }

    @Test
    void testUsernameEsNullPorDefecto() {
        assertNull(usuario.getUsername());
    }

    @Test
    void testEmailEsNullPorDefecto() {
        assertNull(usuario.getEmail());
    }

    @Test
    void testPasswordEsNullPorDefecto() {
        assertNull(usuario.getPassword());
    }

    @Test
    void testRoleEsNullPorDefecto() {
        assertNull(usuario.getRole());
    }
}
