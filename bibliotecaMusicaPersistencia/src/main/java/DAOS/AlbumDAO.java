/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.AlbumEntidad;
import Exception.PersistenciaException;
import Interfaces.IAlbumDAO;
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
public class AlbumDAO implements IAlbumDAO {

    private final IConexion conexion;

    public AlbumDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public AlbumEntidad insertarAlbum(AlbumEntidad Album) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<AlbumEntidad> albumes = bd.getCollection("albumes", AlbumEntidad.class);

            albumes.insertOne(Album);

            return Album;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public AlbumEntidad actualizarAlbum(AlbumEntidad Album) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<AlbumEntidad> albumes = bd.getCollection("albumes", AlbumEntidad.class);

            albumes.updateOne(
                    Filters.eq("_id", Album.getId()),
                    Updates.combine(
                            Updates.set("artistaId", Album.getIdArtista()),
                            Updates.set("nombre", Album.getNombre()),
                            Updates.set("fechaLanzamiento", Album.getFechaLanzamiento()),
                            Updates.set("generoMusical", Album.getGeneroMusical()),
                            Updates.set("imagenPortada", Album.getImagenPortadaURL())
                    )
            );

            return Album;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public AlbumEntidad buscarAlbum(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<AlbumEntidad> albumes = bd.getCollection("albumes", AlbumEntidad.class);

            AlbumEntidad album = albumes.find(Filters.eq("_id", id)).first();

            return album;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public AlbumEntidad eliminarAlbum(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<AlbumEntidad> albumes = bd.getCollection("albumes", AlbumEntidad.class);

            AlbumEntidad album = albumes.find(Filters.eq("_id", id)).first();
            albumes.deleteOne(Filters.eq("_id", id));

            return album;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<AlbumEntidad> listarAlbums() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<AlbumEntidad> albumes = bd.getCollection("albumes", AlbumEntidad.class);

            List<AlbumEntidad> LUsuarios = (List<AlbumEntidad>) albumes.find().into(new ArrayList<>());

            return LUsuarios;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<AlbumEntidad> insertarAlbumes(List<AlbumEntidad> listaAlbumes) throws PersistenciaException {
        if (listaAlbumes == null || listaAlbumes.isEmpty()) {
            return new ArrayList<>();
        }

        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<AlbumEntidad> coleccionAlbumes = bd.getCollection("albumes", AlbumEntidad.class);

            coleccionAlbumes.insertMany(listaAlbumes);
            return listaAlbumes;
        } catch (Exception ex) {
            throw new PersistenciaException("No se pudieron insertar los álbumes: " + ex.getMessage());
        }
    }

}
