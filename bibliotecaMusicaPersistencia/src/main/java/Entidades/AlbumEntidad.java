/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Enums.GeneroMusicalEnum;
import java.time.LocalDate;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class AlbumEntidad {
    private ObjectId id;
    private ObjectId idArtista;
    private String nombre;
    private String imagenPortadaURL;
    private LocalDate fechaLanzamiento;
    private GeneroMusicalEnum generoMusical;
    private List<CancionEntidad> canciones;

    public AlbumEntidad() {
    }

    public AlbumEntidad(String nombre, LocalDate fechaLanzamiento, GeneroMusicalEnum generoMusical) {
        this.nombre = nombre;
        this.fechaLanzamiento = fechaLanzamiento;
        this.generoMusical = generoMusical;
    }

    public AlbumEntidad(String nombre, String imagenPortadaURL, LocalDate fechaLanzamiento, GeneroMusicalEnum generoMusical) {
        this.nombre = nombre;
        this.imagenPortadaURL = imagenPortadaURL;
        this.fechaLanzamiento = fechaLanzamiento;
        this.generoMusical = generoMusical;
    }

    public AlbumEntidad(String nombre, String imagenPortadaURL, LocalDate fechaLanzamiento, GeneroMusicalEnum generoMusical, List<CancionEntidad> canciones) {
        this.nombre = nombre;
        this.imagenPortadaURL = imagenPortadaURL;
        this.fechaLanzamiento = fechaLanzamiento;
        this.generoMusical = generoMusical;
        this.canciones = canciones;
    }

    public AlbumEntidad(ObjectId idArtista, String nombre, String imagenPortadaURL, LocalDate fechaLanzamiento, GeneroMusicalEnum generoMusical, List<CancionEntidad> canciones) {
        this.idArtista = idArtista;
        this.nombre = nombre;
        this.imagenPortadaURL = imagenPortadaURL;
        this.fechaLanzamiento = fechaLanzamiento;
        this.generoMusical = generoMusical;
        this.canciones = canciones;
    }

    public AlbumEntidad(ObjectId id, ObjectId idArtista, String nombre, String imagenPortadaURL, LocalDate fechaLanzamiento, GeneroMusicalEnum generoMusical, List<CancionEntidad> canciones) {
        this.id = id;
        this.idArtista = idArtista;
        this.nombre = nombre;
        this.imagenPortadaURL = imagenPortadaURL;
        this.fechaLanzamiento = fechaLanzamiento;
        this.generoMusical = generoMusical;
        this.canciones = canciones;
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

    public String getImagenPortadaURL() {
        return imagenPortadaURL;
    }

    public void setImagenPortadaURL(String imagenPortadaURL) {
        this.imagenPortadaURL = imagenPortadaURL;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public GeneroMusicalEnum getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(GeneroMusicalEnum generoMusical) {
        this.generoMusical = generoMusical;
    }

    public List<CancionEntidad> getCanciones() {
        return canciones;
    }

    public void setCanciones(List<CancionEntidad> canciones) {
        this.canciones = canciones;
    }

    public ObjectId getIdArtista() {
        return idArtista;
    }

    public void setIdArtista(ObjectId idArtista) {
        this.idArtista = idArtista;
    }

    @Override
    public String toString() {
        return "AlbumEntidad{" + "id=" + id + ", idArtista=" + idArtista + ", nombre=" + nombre + ", imagenPortadaURL=" + imagenPortadaURL + ", fechaLanzamiento=" + fechaLanzamiento + ", generoMusical=" + generoMusical + ", canciones=" + canciones + '}';
    }
   
    
}
