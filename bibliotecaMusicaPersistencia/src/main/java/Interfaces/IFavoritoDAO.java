/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.FavoritoEntidad;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface IFavoritoDAO {
    public FavoritoEntidad insertarFavorito(FavoritoEntidad Favorito) throws PersistenciaException;

    public FavoritoEntidad actualizarFavorito(FavoritoEntidad Favorito) throws PersistenciaException;

    public FavoritoEntidad buscarFavorito(ObjectId id) throws PersistenciaException;

    public FavoritoEntidad eliminarFavorito(ObjectId id) throws PersistenciaException;

    public List<FavoritoEntidad> listarFavoritos() throws PersistenciaException;
}
