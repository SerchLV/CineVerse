package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import modelo.Movie;
import util.JPAUtil;

import java.util.List;

public class MovieDAO {

    private EntityManager emInyectado;

    public MovieDAO() {
    }

    public MovieDAO(EntityManager em) {
        this.emInyectado = em;
    }

    private EntityManager getEM() {
        return emInyectado != null ? emInyectado : JPAUtil.getEntityManager();
    }

    public void save(Movie movie) {

        EntityManager em = getEM();

        try {

            em.getTransaction().begin();

            em.persist(movie);

            em.getTransaction().commit();

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public List<Movie> findAll() {

        EntityManager em = getEM();

        try {

            TypedQuery<Movie> query
                    = em.createQuery(
                            "SELECT m FROM Movie m",
                            Movie.class
                    );

            return query.getResultList();

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public Movie findById(Long id) {

        EntityManager em = getEM();

        try {

            return em.find(Movie.class, id);

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public void delete(Long id) {

        EntityManager em = getEM();

        try {

            em.getTransaction().begin();

            Movie movie
                    = em.find(Movie.class, id);

            if (movie != null) {

                em.remove(movie);
            }

            em.getTransaction().commit();

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public void update(Movie movie) {

        EntityManager em = getEM();

        try {

            em.getTransaction().begin();

            em.merge(movie);

            em.getTransaction().commit();

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public List<Movie> buscarPorTitulo(String titulo) {

        EntityManager em = getEM();

        try {

            TypedQuery<Movie> query
                    = em.createQuery(
                            "SELECT m FROM Movie m WHERE LOWER(m.titulo) LIKE LOWER(:titulo)",
                            Movie.class
                    );

            query.setParameter(
                    "titulo",
                    "%" + titulo + "%"
            );

            return query.getResultList();

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }

    public List<Movie> buscarPorGenero(String genero) {

        EntityManager em = getEM();

        try {

            TypedQuery<Movie> query
                    = em.createQuery(
                            "SELECT m FROM Movie m WHERE LOWER(m.genero) = LOWER(:genero)",
                            Movie.class
                    );

            query.setParameter(
                    "genero",
                    genero
            );

            return query.getResultList();

        } finally {

            if (emInyectado == null) {
                em.close();
            }
        }
    }
}
