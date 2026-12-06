/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Enums.GeneroMusicalEnum;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class CancionEntidad {
    private ObjectId id;
    private ObjectId idAlbum;
    private String titulo;
    private Integer numeroPista;
    private Integer segundosDuracion;
    private GeneroMusicalEnum generoMusical;

    public CancionEntidad() {
    }

    public CancionEntidad(String titulo, Integer numeroPista, Integer segundosDuracion, GeneroMusicalEnum generoMusical) {
        this.titulo = titulo;
        this.numeroPista = numeroPista;
        this.segundosDuracion = segundosDuracion;
        this.generoMusical = generoMusical;
    }

    public CancionEntidad(ObjectId idAlbum, String titulo, Integer numeroPista, Integer segundosDuracion, GeneroMusicalEnum generoMusical) {
        this.idAlbum = idAlbum;
        this.titulo = titulo;
        this.numeroPista = numeroPista;
        this.segundosDuracion = segundosDuracion;
        this.generoMusical = generoMusical;
    }    

    public CancionEntidad(ObjectId id, ObjectId idAlbum, String titulo, Integer numeroPista, Integer segundosDuracion, GeneroMusicalEnum generoMusical) {
        this.id = id;
        this.idAlbum = idAlbum;
        this.titulo = titulo;
        this.numeroPista = numeroPista;
        this.segundosDuracion = segundosDuracion;
        this.generoMusical = generoMusical;
    }
    
    

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getSegundosDuracion() {
        return segundosDuracion;
    }

    public void setSegundosDuracion(Integer segundosDuracion) {
        this.segundosDuracion = segundosDuracion;
    }

    public ObjectId getIdAlbum() {
        return idAlbum;
    }

    public void setIdAlbum(ObjectId idAlbum) {
        this.idAlbum = idAlbum;
    }

    public Integer getNumeroPista() {
        return numeroPista;
    }

    public void setNumeroPista(Integer numeroPista) {
        this.numeroPista = numeroPista;
    }

    public GeneroMusicalEnum getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(GeneroMusicalEnum generoMusical) {
        this.generoMusical = generoMusical;
    }

    @Override
    public String toString() {
        return "CancionEntidad{" + "id=" + id + ", idAlbum=" + idAlbum + ", titulo=" + titulo + ", numeroPista=" + numeroPista + ", segundosDuracion=" + segundosDuracion + ", generoMusical=" + generoMusical + '}';
    }
    
    
    
}
