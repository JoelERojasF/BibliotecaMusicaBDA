/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.ArtistaEntidad;
import Exception.PersistenciaException;
import Interfaces.IArtistaDAO;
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
public class ArtistaDAO implements IArtistaDAO {

    private final IConexion conexion;

    public ArtistaDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public ArtistaEntidad insertarArtista(ArtistaEntidad Artista) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ArtistaEntidad> artistas = bd.getCollection("artistas", ArtistaEntidad.class);

            artistas.insertOne(Artista);

            return Artista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ArtistaEntidad actualizarArtista(ArtistaEntidad Artista) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ArtistaEntidad> artistas = bd.getCollection("artistas", ArtistaEntidad.class);

            artistas.updateOne(
                    Filters.eq("_id", Artista.getId()),
                    Updates.combine(
                            Updates.set("nombre", Artista.getNombre()),
                            Updates.set("imagenURL", Artista.getImagenURL()),
                            Updates.set("generoMusical", Artista.getGeneroMusical()),
                            Updates.set("tipo", Artista.getTipo()),
                            Updates.set("integrantes", Artista.getIntegrantes())
                    )
            );

            return Artista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ArtistaEntidad buscarArtista(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ArtistaEntidad> artistas = bd.getCollection("artistas", ArtistaEntidad.class);

            ArtistaEntidad artista = artistas.find(Filters.eq("_id", id)).first();

            return artista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ArtistaEntidad eliminarArtista(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ArtistaEntidad> artistas = bd.getCollection("artistas", ArtistaEntidad.class);

            ArtistaEntidad artista = artistas.find(Filters.eq("_id", id)).first();
            artistas.deleteOne(Filters.eq("_id", id));

            return artista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<ArtistaEntidad> listarArtistas() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ArtistaEntidad> artistas = bd.getCollection("artistas", ArtistaEntidad.class);

            List<ArtistaEntidad> LArtistas = (List<ArtistaEntidad>) artistas.find().into(new ArrayList<>());

            return LArtistas;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<ArtistaEntidad> insertarArtistas(List<ArtistaEntidad> listaArtistas) throws PersistenciaException {
        if (listaArtistas == null || listaArtistas.isEmpty()) {
            return new ArrayList<>();
        }

        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ArtistaEntidad> artistas = bd.getCollection("artistas", ArtistaEntidad.class);
            artistas.insertMany(listaArtistas);
            return listaArtistas;

        } catch (Exception ex) {
            throw new PersistenciaException("No se pudieron insertar los artistas: " + ex.getMessage());
        }
    }

}
