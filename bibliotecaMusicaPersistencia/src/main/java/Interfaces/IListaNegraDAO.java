/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Enums.GeneroMusicalEnum;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface IListaNegraDAO {
    public GeneroMusicalEnum insertarBloqueado(ObjectId idUsuario, GeneroMusicalEnum bloqueado) throws PersistenciaException;

    public Boolean buscarBloqueado(ObjectId idUsuario, GeneroMusicalEnum bloqueado) throws PersistenciaException;

    public Boolean eliminarBloqueado(ObjectId idUsuario, GeneroMusicalEnum bloqueado) throws PersistenciaException;

    public List<GeneroMusicalEnum> listarBloqueados(ObjectId idUsuario) throws PersistenciaException;
}
