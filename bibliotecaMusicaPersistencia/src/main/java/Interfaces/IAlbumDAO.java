/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.AlbumEntidad;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface IAlbumDAO {

    public AlbumEntidad insertarAlbum(AlbumEntidad Album) throws PersistenciaException;

    public List<AlbumEntidad> insertarAlbumes(List<AlbumEntidad> albumes) throws PersistenciaException;

    public AlbumEntidad actualizarAlbum(AlbumEntidad Album) throws PersistenciaException;

    public AlbumEntidad buscarAlbum(ObjectId id) throws PersistenciaException;

    public AlbumEntidad eliminarAlbum(ObjectId id) throws PersistenciaException;

    public List<AlbumEntidad> listarAlbums() throws PersistenciaException;
}
