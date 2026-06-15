package dao;

import jakarta.persistence.EntityManager;
import modelo.Usuario;
import util.JPAUtil;

public class UsuarioDAO {

    private EntityManager emInyectado;

    public UsuarioDAO() {
    }

    public UsuarioDAO(EntityManager em) {
        this.emInyectado = em;
    }

    private EntityManager getEM() {
        return emInyectado != null ? emInyectado : JPAUtil.getEntityManager();
    }

    public void save(Usuario usuario) {

        EntityManager em = getEM();

        try {

            em.getTransaction().begin();

            em.persist(usuario);

            em.getTransaction().commit();

        } finally {
            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public Usuario findById(Long id) {

        EntityManager em = getEM();

        try {

            return em.find(Usuario.class, id);

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public Usuario buscarPorUsername(String username) {

        EntityManager em = getEM();

        try {

            return em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.username = :username",
                    Usuario.class)
                    .setParameter("username", username)
                    .getSingleResult();

        } catch (Exception e) {

            return null;

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public Usuario buscarPorEmail(String email) {

        EntityManager em = getEM();

        try {

            return em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.email = :email",
                    Usuario.class)
                    .setParameter("email", email)
                    .getSingleResult();

        } catch (Exception e) {

            return null;

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }
}
