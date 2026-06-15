package controlador;

import dao.MovieDAO;
import dao.UserMovieDAO;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import modelo.Movie;
import modelo.UserMovie;
import modelo.Usuario;
import java.io.Serializable;

@Named
@ViewScoped
// PATRON FACADE: centraliza y simplifica operaciones entre MovieDAO y UserMovieDAO
public class UserMovieBean implements Serializable {

    private UserMovieDAO userMovieDAO;
    private MovieDAO movieDAO;

    @Inject
    private SesionBean sesionBean;

    public UserMovieBean() {
        this.userMovieDAO = new UserMovieDAO();
        this.movieDAO = new MovieDAO();
    }

    // Pruebas
    public UserMovieBean(UserMovieDAO userMovieDAO, MovieDAO movieDAO, SesionBean sesionBean) {
        this.userMovieDAO = userMovieDAO;
        this.movieDAO = movieDAO;
        this.sesionBean = sesionBean;
    }

    // FACADE: oculta la complejidad de coordinar dos DAOs
    private UserMovie obtenerOCrear(Long movieId) {
        Usuario usuario = sesionBean.getUsuario();
        UserMovie existing = userMovieDAO
                .encontrarPorUsuarioYPelicula(usuario.getId(), movieId);
        if (existing != null) {
            return existing;
        }
        Movie movie = movieDAO.findById(movieId);
        UserMovie nuevo = new UserMovie();
        nuevo.setUsuario(usuario);
        nuevo.setPelicula(movie);
        return nuevo;
    }

    public void marcarFavorita(Long movieId) {
        UserMovie um = obtenerOCrear(movieId);
        um.setFavorita(!um.isFavorita());
        userMovieDAO.saveOrUpdate(um);
    }

    public void marcarVista(Long movieId) {
        UserMovie um = obtenerOCrear(movieId);
        um.setVista(!um.isVista());
        userMovieDAO.saveOrUpdate(um);
    }

    public void marcarLike(Long movieId) {
        UserMovie um = obtenerOCrear(movieId);
        um.setLiked(true);
        um.setDisliked(false);
        userMovieDAO.saveOrUpdate(um);
    }

    public void marcarDislike(Long movieId) {
        UserMovie um = obtenerOCrear(movieId);
        um.setDisliked(true);
        um.setLiked(false);
        userMovieDAO.saveOrUpdate(um);
    }

    public void marcarWatchlist(Long movieId) {
        UserMovie um = obtenerOCrear(movieId);
        um.setWatchlist(!um.isWatchlist());
        userMovieDAO.saveOrUpdate(um);
    }
}
