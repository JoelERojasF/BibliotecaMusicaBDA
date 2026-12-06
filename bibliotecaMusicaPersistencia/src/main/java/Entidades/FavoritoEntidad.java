/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Enums.GeneroMusicalEnum;
import Enums.TipoFavoritoEnum;
import java.time.LocalDateTime;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class FavoritoEntidad {
    private ObjectId id;
    private TipoFavoritoEnum tipo;
    private ObjectId idItem;
    private GeneroMusicalEnum generoMusical;
    private LocalDateTime fechaHoraAgregado;

    public FavoritoEntidad() {
    }

    public FavoritoEntidad(TipoFavoritoEnum tipo, ObjectId idItem, GeneroMusicalEnum generoMusical, LocalDateTime fechaHoraAgregado) {
        this.tipo = tipo;
        this.idItem = idItem;
        this.generoMusical = generoMusical;
        this.fechaHoraAgregado = fechaHoraAgregado;
    }

    public FavoritoEntidad(ObjectId id, TipoFavoritoEnum tipo, ObjectId idItem, GeneroMusicalEnum generoMusical, LocalDateTime fechaHoraAgregado) {
        this.id = id;
        this.tipo = tipo;
        this.idItem = idItem;
        this.generoMusical = generoMusical;
        this.fechaHoraAgregado = fechaHoraAgregado;
    }
    
    

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public TipoFavoritoEnum getTipo() {
        return tipo;
    }

    public void setTipo(TipoFavoritoEnum tipo) {
        this.tipo = tipo;
    }

    public ObjectId getIdItem() {
        return idItem;
    }

    public void setIdItem(ObjectId idItem) {
        this.idItem = idItem;
    }

    public GeneroMusicalEnum getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(GeneroMusicalEnum generoMusical) {
        this.generoMusical = generoMusical;
    }

    public LocalDateTime getFechaHoraAgregado() {
        return fechaHoraAgregado;
    }

    public void setFechaHoraAgregado(LocalDateTime fechaHoraAgregado) {
        this.fechaHoraAgregado = fechaHoraAgregado;
    }

    @Override
    public String toString() {
        return "FavoritoEntidad{" + "id=" + id + ", tipo=" + tipo + ", idItem=" + idItem + ", generoMusical=" + generoMusical + ", fechaHoraAgregado=" + fechaHoraAgregado + '}';
    }
    
    
}
