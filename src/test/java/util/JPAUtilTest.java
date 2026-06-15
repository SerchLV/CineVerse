package util;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JPAUtilTest {

    @Test
    void getEntityManagerDebeRetornarInstanciaNoNula() {
        EntityManager em = JPAUtil.getEntityManager();
        assertNotNull(em);
        em.close();
    }

    @Test
    void getEntityManagerDebeRetornarInstanciaFuncional() {
        EntityManager em = JPAUtil.getEntityManager();
        assertTrue(em.isOpen());
        em.close();
    }

    @Test
    void getEntityManagerDebeRetornarNuevaInstanciaEnCadaLlamada() {
        EntityManager em1 = JPAUtil.getEntityManager();
        EntityManager em2 = JPAUtil.getEntityManager();
        assertNotSame(em1, em2);
        em1.close();
        em2.close();
    }
}
