/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.ArtistaEntidad;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface IArtistaDAO {

    public ArtistaEntidad insertarArtista(ArtistaEntidad Artista) throws PersistenciaException;

    public List<ArtistaEntidad> insertarArtistas(List<ArtistaEntidad> artistas) throws PersistenciaException;

    public ArtistaEntidad actualizarArtista(ArtistaEntidad Artista) throws PersistenciaException;

    public ArtistaEntidad buscarArtista(ObjectId id) throws PersistenciaException;

    public ArtistaEntidad eliminarArtista(ObjectId id) throws PersistenciaException;

    public List<ArtistaEntidad> listarArtistas() throws PersistenciaException;

}
