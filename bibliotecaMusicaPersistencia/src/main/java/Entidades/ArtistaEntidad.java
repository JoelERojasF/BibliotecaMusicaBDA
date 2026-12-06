/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Enums.GeneroMusicalEnum;
import Enums.TipoArtistaEnum;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class ArtistaEntidad {
    private ObjectId id;
    private String nombre;
    private String imagenURL;
    private GeneroMusicalEnum generoMusical;
    private TipoArtistaEnum tipo;
    private List<IntegranteEntidad> integrantes;

    public ArtistaEntidad() {
    }

    public ArtistaEntidad(String nombre, GeneroMusicalEnum generoMusical, TipoArtistaEnum tipo) {
        this.nombre = nombre;
        this.generoMusical = generoMusical;
        this.tipo = tipo;
        integrantes = new ArrayList<>();
    }

    public ArtistaEntidad(String nombre, String imagenURL, GeneroMusicalEnum generoMusical, TipoArtistaEnum tipo) {
        this.nombre = nombre;
        this.imagenURL = imagenURL;
        this.generoMusical = generoMusical;
        this.tipo = tipo;
        integrantes = new ArrayList<>();
    }

    public ArtistaEntidad(String nombre, String imagenURL, GeneroMusicalEnum generoMusical, TipoArtistaEnum tipo, List<IntegranteEntidad> integrantes) {
        this.nombre = nombre;
        this.imagenURL = imagenURL;
        this.generoMusical = generoMusical;
        this.tipo = tipo;
        this.integrantes = integrantes;
    }

    public ArtistaEntidad(ObjectId id, String nombre, String imagenURL, GeneroMusicalEnum generoMusical, TipoArtistaEnum tipo, List<IntegranteEntidad> integrantes) {
        this.id = id;
        this.nombre = nombre;
        this.imagenURL = imagenURL;
        this.generoMusical = generoMusical;
        this.tipo = tipo;
        this.integrantes = integrantes;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagenURL() {
        return imagenURL;
    }

    public void setImagenURL(String imagenURLURL) {
        this.imagenURL = imagenURLURL;
    }

    public GeneroMusicalEnum getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(GeneroMusicalEnum generoMusical) {
        this.generoMusical = generoMusical;
    }

    public TipoArtistaEnum getTipo() {
        return tipo;
    }

    public void setTipo(TipoArtistaEnum tipo) {
        this.tipo = tipo;
    }

    public List<IntegranteEntidad> getIntegrantes() {
        return integrantes;
    }

    public void setIntegrantes(List<IntegranteEntidad> integrantes) {
        this.integrantes = integrantes;
    }
    
    

    @Override
    public String toString() {
        return "ArtistaEntidad{" + "id=" + id + ", nombre=" + nombre + ", imagenURL=" + imagenURL + ", generoMusical=" + generoMusical + ", tipo=" + tipo + ", integrantes=" + integrantes + '}';
    }
    
    
            
}
