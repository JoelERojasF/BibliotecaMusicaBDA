/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.CancionEntidad;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface ICancionDAO {
    public CancionEntidad insertarCancion(CancionEntidad Cancion) throws PersistenciaException;
    
    public List<CancionEntidad> insertarCanciones(List<CancionEntidad> canciones) throws PersistenciaException;

    public CancionEntidad actualizarCancion(CancionEntidad Cancion) throws PersistenciaException;

    public CancionEntidad buscarCancion(ObjectId id) throws PersistenciaException;

    public CancionEntidad eliminarCancion(ObjectId id) throws PersistenciaException;

    public List<CancionEntidad> listarCanciones() throws PersistenciaException;
}
