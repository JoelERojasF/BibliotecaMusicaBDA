/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.CancionEntidad;
import Exception.PersistenciaException;
import Interfaces.ICancionDAO;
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
public class CacnionDAO implements ICancionDAO {

    private final IConexion conexion;

    public CacnionDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public CancionEntidad insertarCancion(CancionEntidad Cancion) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CancionEntidad> canciones = bd.getCollection("canciones", CancionEntidad.class);

            canciones.insertOne(Cancion);

            return Cancion;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public CancionEntidad actualizarCancion(CancionEntidad Cancion) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CancionEntidad> canciones = bd.getCollection("canciones", CancionEntidad.class);

            canciones.updateOne(
                    Filters.eq("_id", Cancion.getId()),
                    Updates.combine(
                            Updates.set("albumId", Cancion.getIdAlbum()),
                            Updates.set("titulo", Cancion.getTitulo()),
                            Updates.set("duracionSegundos", Cancion.getSegundosDuracion()),
                            Updates.set("numeroPista", Cancion.getNumeroPista()),
                            Updates.set("generoMusical", Cancion.getGeneroMusical())
                    )
            );

            return Cancion;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public CancionEntidad buscarCancion(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CancionEntidad> canciones = bd.getCollection("canciones", CancionEntidad.class);

            CancionEntidad usuasio = canciones.find(Filters.eq("_id", id)).first();

            return usuasio;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public CancionEntidad eliminarCancion(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CancionEntidad> canciones = bd.getCollection("canciones", CancionEntidad.class);

            CancionEntidad Cancion = canciones.find(Filters.eq("_id", id)).first();
            canciones.deleteOne(Filters.eq("_id", id));

            return Cancion;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<CancionEntidad> listarCanciones() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CancionEntidad> canciones = bd.getCollection("canciones", CancionEntidad.class);

            List<CancionEntidad> LCanciones = (List<CancionEntidad>) canciones.find().into(new ArrayList<>());

            return LCanciones;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<CancionEntidad> insertarCanciones(List<CancionEntidad> listaCanciones) throws PersistenciaException {
        if (listaCanciones == null || listaCanciones.isEmpty()) {
            return new ArrayList<>();
        }

        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CancionEntidad> coleccionCanciones = bd.getCollection("canciones", CancionEntidad.class);

            coleccionCanciones.insertMany(listaCanciones);
            return listaCanciones;
        } catch (Exception ex) {
            throw new PersistenciaException("No se pudieron insertar las canciones: " + ex.getMessage());
        }
    }

}
