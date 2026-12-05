/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.UsuarioEntidad;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface IUsuarioDAO {
    public UsuarioEntidad insertarUsuario(UsuarioEntidad Usuario) throws PersistenciaException;

    public UsuarioEntidad actualizarUsuario(UsuarioEntidad Usuario) throws PersistenciaException;

    public UsuarioEntidad buscarUsuario(ObjectId id) throws PersistenciaException;

    public UsuarioEntidad eliminarUsuario(ObjectId id) throws PersistenciaException;

    public List<UsuarioEntidad> listarUsuarios() throws PersistenciaException;
}
