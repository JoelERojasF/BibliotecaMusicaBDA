/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class CancionEntidad {
    private ObjectId id;
    private String titulo;
    private Integer segundosDuracion;

    public CancionEntidad() {
    }

    public CancionEntidad(ObjectId id, String titulo, Integer segundosDuracion) {
        this.id = id;
        this.titulo = titulo;
        this.segundosDuracion = segundosDuracion;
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

    @Override
    public String toString() {
        return "CancionEntidad{" + "id=" + id + ", titulo=" + titulo + ", segundosDuracion=" + segundosDuracion + '}';
    }
    
    
}
