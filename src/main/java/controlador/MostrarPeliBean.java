package controlador;

import dao.MovieDAO;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import modelo.Movie;
import java.io.Serializable;

@Named
@ViewScoped
public class MostrarPeliBean implements Serializable {

    private Long id;
    private Movie pelicula;
    private MovieDAO dao;

    public MostrarPeliBean() {
        this.dao = new MovieDAO();
    }

    // pruebas
    public MostrarPeliBean(MovieDAO dao) {
        this.dao = dao;
    }

    public void cargar() {
        if (id != null) {
            pelicula = dao.findById(id);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
        cargar();
    }

    public Movie getPelicula() {
        return pelicula;
    }
}
