package controlador;

import dao.UserMovieDAO;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import modelo.UserMovie;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class PerfilBean implements Serializable {

    private List<UserMovie> favoritas;
    private List<UserMovie> likes;
    private List<UserMovie> dislikes;
    private List<UserMovie> vistas;
    private List<UserMovie> watchlist;

    @Inject
    private SesionBean sesionBean;

    private UserMovieDAO dao;

    public PerfilBean() {
        this.dao = new UserMovieDAO();
    }

    // pruebas
    public PerfilBean(UserMovieDAO dao, SesionBean sesionBean) {
        this.dao = dao;
        this.sesionBean = sesionBean;
    }

    @PostConstruct
    public void init() {
        favoritas = new ArrayList<>();
        likes = new ArrayList<>();
        dislikes = new ArrayList<>();
        vistas = new ArrayList<>();
        watchlist = new ArrayList<>();

        List<UserMovie> registros
                = dao.obtenerPorUsuario(
                        sesionBean.getUsuario().getId()
                );

        for (UserMovie um : registros) {
            if (um.isFavorita()) {
                favoritas.add(um);
            }
            if (um.isLiked()) {
                likes.add(um);
            }
            if (um.isDisliked()) {
                dislikes.add(um);
            }
            if (um.isVista()) {
                vistas.add(um);
            }
            if (um.isWatchlist()) {
                watchlist.add(um);
            }
        }
    }

    public List<UserMovie> getFavoritas() {
        return favoritas;
    }

    public List<UserMovie> getLikes() {
        return likes;
    }

    public List<UserMovie> getDislikes() {
        return dislikes;
    }

    public List<UserMovie> getVistas() {
        return vistas;
    }

    public List<UserMovie> getWatchlist() {
        return watchlist;
    }
}
