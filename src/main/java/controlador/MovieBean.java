package controlador;

import dao.MovieDAO;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import modelo.Movie;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class MovieBean implements Serializable {

    // PATRON STRATEGY - interfaz interna para búsquedas
    private interface BusquedaStrategy {

        List<Movie> buscar(String criterio);
    }

    // Estrategia concreta 1: búsqueda por título
    private class BusquedaPorTitulo implements BusquedaStrategy {

        @Override
        public List<Movie> buscar(String criterio) {
            return dao.buscarPorTitulo(criterio);
        }
    }

    // Estrategia concreta 2: búsqueda por género
    private class BusquedaPorGenero implements BusquedaStrategy {

        @Override
        public List<Movie> buscar(String criterio) {
            return dao.buscarPorGenero(criterio);
        }
    }

    private Movie movie = new Movie();
    private List<Movie> movies;
    private boolean editing = false;
    private String busqueda;
    private String generoBusqueda;
    private MovieDAO dao;

    public MovieBean() {
        this.dao = new MovieDAO();
    }

    public MovieBean(MovieDAO dao) {
        this.dao = dao;
    }

    @PostConstruct
    public void init() {
        movies = dao.findAll();
    }

    // Usa el PATRON STRATEGY internamente
    public List<Movie> ejecutarBusqueda(String criterio) {
        if (criterio != null && !criterio.isEmpty()) {
            BusquedaStrategy estrategia = new BusquedaPorTitulo();
            return estrategia.buscar(criterio);
        }
        return dao.findAll();
    }

    // Usa el PATRON STRATEGY internamente
    public List<Movie> ejecutarFiltroGenero(String genero) {
        if (genero != null && !genero.isEmpty()) {
            BusquedaStrategy estrategia = new BusquedaPorGenero();
            return estrategia.buscar(genero);
        }
        return dao.findAll();
    }

    public void guardarMovie(Movie movie) {
        dao.save(movie);
        this.movie = new Movie();
        movies = dao.findAll();
    }

    public void eliminarMovie(Long id) {
        dao.delete(id);
        movies = dao.findAll();
    }

    public void actualizarMovie(Movie movie) {
        dao.update(movie);
        this.movie = new Movie();
        editing = false;
        movies = dao.findAll();
    }

    public String getMensajeGuardado(Movie movie) {
        return movie.getTitulo() != null ? movie.getTitulo() : "";
    }

    public String getMensajeActualizado(Movie movie) {
        return movie.getTitulo() != null ? movie.getTitulo() : "";
    }

    public FacesMessage crearMensajeGuardado(String titulo) {
        return new FacesMessage(FacesMessage.SEVERITY_INFO, "Película guardada", titulo);
    }

    public FacesMessage crearMensajeActualizado(String titulo) {
        return new FacesMessage(FacesMessage.SEVERITY_INFO, "Película actualizada", titulo);
    }

    public FacesMessage crearMensajeEliminado(String etiqueta) {
        return new FacesMessage(FacesMessage.SEVERITY_WARN, etiqueta, null);
    }

    public void save() {
        guardarMovie(movie);
        FacesContext.getCurrentInstance()
                .addMessage(null, crearMensajeGuardado(movie.getTitulo()));
    }

    public void deleteMovie(Long id) {
        eliminarMovie(id);
        String mensaje = FacesContext.getCurrentInstance()
                .getApplication()
                .getResourceBundle(FacesContext.getCurrentInstance(), "msgs")
                .getString("app.anuncio.eliminacion");
        FacesContext.getCurrentInstance()
                .addMessage(null, crearMensajeEliminado(mensaje));
    }

    public void updateMovie() {
        actualizarMovie(movie);
        FacesContext.getCurrentInstance()
                .addMessage(null, crearMensajeActualizado(movie.getTitulo()));
    }

    // PATRON STRATEGY: selecciona estrategia de búsqueda por título
    public void buscar() {
        movies = ejecutarBusqueda(busqueda);
    }

    // PATRON STRATEGY: selecciona estrategia de búsqueda por género
    public void filtrarGenero() {
        movies = ejecutarFiltroGenero(generoBusqueda);
    }

    public void editMovie(Movie movie) {
        this.movie = movie;
        editing = true;
    }

    public boolean isEditing() {
        return editing;
    }

    public void setEditing(boolean editing) {
        this.editing = editing;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public String getBusqueda() {
        return busqueda;
    }

    public void setBusqueda(String busqueda) {
        this.busqueda = busqueda;
    }

    public String getGeneroBusqueda() {
        return generoBusqueda;
    }

    public void setGeneroBusqueda(String generoBusqueda) {
        this.generoBusqueda = generoBusqueda;
    }
}
