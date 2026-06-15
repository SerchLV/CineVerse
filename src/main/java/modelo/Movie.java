package modelo;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "peliculas")
public class Movie {

    @OneToMany(mappedBy = "pelicula")
    private List<UserMovie> usuarios;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String genero;

    private String director;

    private Integer anio;

    private String actores;

    private String trailerUrl;

    private String imagenUrl;

    @Column(length = 3000)
    private String descripcion;

    public Movie() {// NOSONAR
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getActores() {
        return actores;
    }

    public void setActores(String actores) {
        this.actores = actores;
    }

    public String getTrailerUrl() {
        return trailerUrl;
    }

    public void setTrailerUrl(String trailerUrl) {
        this.trailerUrl = trailerUrl;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<UserMovie> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<UserMovie> usuarios) {
        this.usuarios = usuarios;
    }

    public String getTrailerEmbedUrl() {

        if (trailerUrl == null || trailerUrl.isEmpty()) {
            return "";
        }

        if (trailerUrl.contains("youtube.com/embed/")) {
            return trailerUrl;
        }

        if (trailerUrl.contains("watch?v=")) {

            String videoId
                    = trailerUrl.substring(
                            trailerUrl.indexOf("watch?v=") + 8
                    );

            int amp = videoId.indexOf("&");

            if (amp != -1) {
                videoId = videoId.substring(0, amp);
            }

            return "https://www.youtube.com/embed/" + videoId;
        }

        if (trailerUrl.contains("youtu.be/")) {

            String videoId
                    = trailerUrl.substring(
                            trailerUrl.lastIndexOf("/") + 1
                    );

            int question = videoId.indexOf("?");

            if (question != -1) {
                videoId = videoId.substring(0, question);
            }

            return "https://www.youtube.com/embed/" + videoId;
        }

        return trailerUrl;
    }
}
