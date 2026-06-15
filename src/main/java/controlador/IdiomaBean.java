package controlador;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Locale;

@Named
@SessionScoped
public class IdiomaBean implements Serializable {

    private String idioma = "es";

    @PostConstruct
    public void init() {
        aplicarLocale();
    }

    public void initConContexto(FacesContext fc) {
        aplicarLocaleConContexto(fc);
    }

    public void cambiarIdioma(String nuevoIdioma) {
        cambiarIdiomaConContexto(nuevoIdioma, FacesContext.getCurrentInstance());
    }

    public void setIdiomaInterno(String idioma) {
        this.idioma = idioma;
    }

    public String aplicarLocaleConContexto(FacesContext fc) {
        if (fc != null && fc.getViewRoot() != null) {
            fc.getViewRoot().setLocale(new Locale(idioma));
        }
        return null;
    }

    public String aplicarLocale() {
        return aplicarLocaleConContexto(FacesContext.getCurrentInstance());
    }

    public void cambiarIdiomaConContexto(String nuevoIdioma, FacesContext fc) {
        this.idioma = nuevoIdioma;
        aplicarLocaleConContexto(fc);
    }

    public String getIdioma() {
        return idioma;
    }

    public String getIdiomaActual() {
        return getIdioma();
    }
}
