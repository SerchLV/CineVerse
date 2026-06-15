package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import modelo.Usuario;
import util.JPAUtil;

public class LoginDAO {

    private EntityManager emInyectado;

    public LoginDAO() {
    }

    public LoginDAO(EntityManager em) {
        this.emInyectado = em;
    }

    private EntityManager getEM() {
        return emInyectado != null ? emInyectado : JPAUtil.getEntityManager();
    }

    public Usuario buscarPorUsername(String username) {

        EntityManager em = getEM();

        try {

            TypedQuery<Usuario> query
                    = em.createQuery(
                            "SELECT u FROM Usuario u WHERE u.username = :username",
                            Usuario.class
                    );

            query.setParameter("username", username);

            return query.getSingleResult();

        } catch (Exception e) {

            return null;

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }
}
