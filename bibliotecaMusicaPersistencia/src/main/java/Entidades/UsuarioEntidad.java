/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Enums.GeneroMusicalEnum;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class UsuarioEntidad {
    private ObjectId id;
    private String nombre;
    private String contrasena;
    private String correo;
    private String fotoPerfilUrl;
    private List<FavoritoEntidad> listaFavoritos;
    private List<GeneroMusicalEnum> listaNegra;

    public UsuarioEntidad() {
    }

    public UsuarioEntidad(String nombre, String contrasena, String correo) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.correo = correo;
        listaFavoritos = new ArrayList<>();
        listaNegra = new ArrayList<>();
    }

    public UsuarioEntidad(String nombre, String contrasena, String correo, String fotoPerfilUrl) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.correo = correo;
        this.fotoPerfilUrl = fotoPerfilUrl;
        listaFavoritos = new ArrayList<>();
        listaNegra = new ArrayList<>();
        
    }

    public UsuarioEntidad(String nombre, String contrasena, String correo, String fotoPerfilUrl, List<FavoritoEntidad> listaFavoritos, List<GeneroMusicalEnum> listaNegra) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.correo = correo;
        this.fotoPerfilUrl = fotoPerfilUrl;
        this.listaFavoritos = listaFavoritos;
        this.listaNegra = listaNegra;
    }

    public UsuarioEntidad(ObjectId id, String nombre, String contrasena, String correo, String fotoPerfilUrl, List<FavoritoEntidad> listaFavoritos, List<GeneroMusicalEnum> listaNegra) {
        this.id = id;
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.correo = correo;
        this.fotoPerfilUrl = fotoPerfilUrl;
        this.listaFavoritos = listaFavoritos;
        this.listaNegra = listaNegra;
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

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getFotoPerfilUrl() {
        return fotoPerfilUrl;
    }

    public void setFotoPerfilUrl(String fotoPerfilUrl) {
        this.fotoPerfilUrl = fotoPerfilUrl;
    }

    public List<FavoritoEntidad> getListaFavoritos() {
        return listaFavoritos;
    }

    public void setListaFavoritos(List<FavoritoEntidad> listaFavoritos) {
        this.listaFavoritos = listaFavoritos;
    }

    public List<GeneroMusicalEnum> getListaNegra() {
        return listaNegra;
    }

    public void setListaNegra(List<GeneroMusicalEnum> listaNegra) {
        this.listaNegra = listaNegra;
    }

    @Override
    public String toString() {
        return "UsuarioEntidad{" + "id=" + id + ", nombre=" + nombre + ", contrasena=" + contrasena + ", correo=" + correo + ", fotoPerfilUrl=" + fotoPerfilUrl + ", listaFavoritos=" + listaFavoritos + ", listaNegra=" + listaNegra + '}';
    }
    
}
