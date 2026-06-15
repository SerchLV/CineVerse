package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    // PATRON SINGLETON: única instancia del EntityManagerFactory
    private static final EntityManagerFactory emf
            = Persistence.createEntityManagerFactory("cineversePU");

    private JPAUtil() {
    }

    // PATRON FACTORY METHOD: forma controlada de obtener EntityManagers
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
