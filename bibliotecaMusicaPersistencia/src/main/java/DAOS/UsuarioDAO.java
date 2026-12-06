/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.UsuarioEntidad;
import Exception.PersistenciaException;
import Interfaces.IUsuarioDAO;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class UsuarioDAO implements IUsuarioDAO{
    
    private final IConexion conexion;

    public UsuarioDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public UsuarioEntidad insertarUsuario(UsuarioEntidad Usuario) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            usuarios.insertOne(Usuario);

            return Usuario;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public UsuarioEntidad actualizarUsuario(UsuarioEntidad Usuario) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            usuarios.updateOne(
                    Filters.eq("_id", Usuario.getId()),
                    Updates.combine(
                            Updates.set("nombre", Usuario.getNombre()),
                            Updates.set("contrasena", Usuario.getContrasena()),
                            Updates.set("correo", Usuario.getCorreo()),
                            Updates.set("fotoPerfilUrl", Usuario.getFotoPerfilUrl()),
                            Updates.set("listaFavoritos", Usuario.getListaFavoritos()),
                            Updates.set("listaNegra", Usuario.getListaNegra())
                    )
            );

            return Usuario;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }    
    }

    @Override
    public UsuarioEntidad buscarUsuario(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            UsuarioEntidad usuario = usuarios.find(Filters.eq("_id", id)).first();

            return usuario;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }    
    }

    @Override
    public UsuarioEntidad eliminarUsuario(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            UsuarioEntidad usuario = usuarios.find(Filters.eq("_id", id)).first();
            usuarios.deleteOne(Filters.eq("_id", id));

            return usuario;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }    
    }

    @Override
    public List<UsuarioEntidad> listarUsuarios() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            List<UsuarioEntidad> LUsuarios= (List<UsuarioEntidad>) usuarios.find().into(new ArrayList<>());

            return LUsuarios;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }    
    }

    
}
