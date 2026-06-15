package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import modelo.UserMovie;
import util.JPAUtil;
import java.util.List;

public class UserMovieDAO {

    private EntityManager emInyectado;

    public UserMovieDAO() {
    }

    public UserMovieDAO(EntityManager em) {
        this.emInyectado = em;
    }

    private EntityManager getEM() {
        return emInyectado != null ? emInyectado : JPAUtil.getEntityManager();
    }

    public void saveOrUpdate(UserMovie userMovie) {
        EntityManager em = getEM();
        try {
            em.getTransaction().begin();
            if (userMovie.getId() == null) {
                em.persist(userMovie);
            } else {
                em.merge(userMovie);
            }
            em.getTransaction().commit();
        } finally {
            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public UserMovie encontrarPorUsuarioYPelicula(Long usuarioId, Long peliculaId) {
        EntityManager em = getEM();
        try {
            TypedQuery<UserMovie> query = em.createQuery(
                    "SELECT um FROM UserMovie um "
                    + "WHERE um.usuario.id = :uid "
                    + "AND um.pelicula.id = :pid",
                    UserMovie.class
            );
            query.setParameter("uid", usuarioId);
            query.setParameter("pid", peliculaId);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public void save(UserMovie userMovie) {
        saveOrUpdate(userMovie);
    }

    public List<UserMovie> obtenerPorUsuario(Long usuarioId) {
        EntityManager em = getEM();
        try {
            TypedQuery<UserMovie> query = em.createQuery(
                    "SELECT um FROM UserMovie um "
                    + "WHERE um.usuario.id = :id",
                    UserMovie.class
            );
            query.setParameter("id", usuarioId);
            return query.getResultList();
        } finally {
            if (emInyectado == null) {
                em.close();
            }
        }
    }
}
