/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Conexion.Conexion;
import Conexion.IConexion;
import DAOS.AlbumDAO;
import DAOS.ArtistaDAO;
import Entidades.AlbumEntidad;
import Enums.GeneroMusicalEnum;
import Interfaces.IAlbumDAO;
import Interfaces.IArtistaDAO;
import Exception.NegocioException;
import Exception.PersistenciaException;
import org.bson.types.ObjectId;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import Entidades.ArtistaEntidad;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author urias
 */
public class ControlAlbum {

    private final IAlbumDAO albumDAO;
    private final IArtistaDAO artistaDAO;

    public ControlAlbum() {
        IConexion conexion = new Conexion();
        albumDAO = new AlbumDAO(conexion);
        artistaDAO = new ArtistaDAO(conexion);
    }

    public AlbumEntidad registrarAlbum(AlbumEntidad album) throws NegocioException {
        validarAlbum(album);

        try {

            if (artistaDAO.buscarArtista(album.getIdArtista()) == null) {

                throw new NegocioException("El artista seleccionado no existe.");
            }

            album.setId(new ObjectId());
            return albumDAO.insertarAlbum(album);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al registrar album.", e);
        }
    }

    public List<AlbumEntidad> consultarAlbumes() throws NegocioException {

        try {
            return albumDAO.listarAlbums();

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al consultar albumes.", e);
        }
    }

    public AlbumEntidad buscarAlbum(ObjectId id) throws NegocioException {

        try {
            return albumDAO.buscarAlbum(id);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al buscar album.", e);
        }
    }

    public List<AlbumEntidad> buscarPorNombre(String nombre) throws NegocioException {
        List<AlbumEntidad> encontrados = new ArrayList<>();

        if (nombre == null || nombre.trim().isEmpty()) {
            return encontrados;
        }

        String busqueda = nombre.trim().toLowerCase();
        List<AlbumEntidad> albumes = consultarAlbumes();

        for (AlbumEntidad album : albumes) {
            if (album.getNombre() != null && album.getNombre().toLowerCase().contains(busqueda)) {
                encontrados.add(album);
            }
        }

        return encontrados;
    }

    public List<AlbumEntidad> consultarPorArtista(ObjectId idArtista) throws NegocioException {
        List<AlbumEntidad> resultado = new ArrayList<>();

        if (idArtista == null) {
            return resultado;
        }

        List<AlbumEntidad> albumes = consultarAlbumes();

        for (AlbumEntidad album : albumes) {
            if (album.getIdArtista() != null && album.getIdArtista().equals(idArtista)) {
                resultado.add(album);
            }
        }

        return resultado;
    }

    public List<AlbumEntidad> consultarPorGenero(GeneroMusicalEnum genero) throws NegocioException {
        List<AlbumEntidad> albumes = consultarAlbumes();
        List<AlbumEntidad> resultado = new ArrayList<>();

        for (AlbumEntidad album : albumes) {
            if (album.getGeneroMusical() == genero) {
                resultado.add(album);
            }
        }

        return resultado;
    }

    public AlbumEntidad actualizarAlbum(AlbumEntidad album) throws NegocioException {
        validarAlbum(album);

        if (album.getId() == null) {

            throw new NegocioException("El album no tiene identificador.");
        }

        try {

            if (artistaDAO.buscarArtista(album.getIdArtista()) == null) {

                throw new NegocioException("El artista no existe.");
            }

            return albumDAO.actualizarAlbum(album);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al actualizar album.", e);
        }
    }

    public List<AlbumEntidad> registrarAlbumesMasivamente(List<AlbumEntidad> albumes, List<ArtistaEntidad> artistas) throws NegocioException {
        if (artistas == null || artistas.isEmpty()) {
            throw new NegocioException("Primero deben estar registrados los artistas.");
        }

        if (albumes == null || albumes.isEmpty()) {
            throw new NegocioException("No hay álbumes para registrar.");
        }

        Map<ObjectId, Integer> cantidadPorArtista = new HashMap<>();

        try {
            
            for (ArtistaEntidad artista : artistas) {
                if (artista == null || artista.getId() == null) {
                    throw new NegocioException("Hay un artista sin identificador.");
                }

                ObjectId idArtista = artista.getId();
                ArtistaEntidad artistaEncontrado = artistaDAO.buscarArtista(idArtista);

                if (artistaEncontrado == null) {
                    throw new NegocioException("No se encontró un artista de la lista en la base de datos.");
                }

                cantidadPorArtista.put(idArtista, 0);
            }

            
            for (AlbumEntidad album : albumes) {
                validarAlbum(album);

                if (album.getImagenPortadaURL() == null || album.getImagenPortadaURL().trim().isEmpty()) {
                    throw new NegocioException("Todos los álbumes deben tener una imagen de portada.");
                }

                ObjectId idArtista = album.getIdArtista();

                if (idArtista == null || !cantidadPorArtista.containsKey(idArtista)) {
                    throw new NegocioException("Un álbum está asociado a un artista que no está en la lista.");
                }

                int cantidadActual = cantidadPorArtista.get(idArtista);
                cantidadPorArtista.put(idArtista, cantidadActual + 1);

                album.setId(new ObjectId());
            }

            
            for (Map.Entry<ObjectId, Integer> entrada : cantidadPorArtista.entrySet()) {
                if (entrada.getValue() < 2) {
                    throw new NegocioException("Cada artista debe tener al menos dos álbumes.");
                }
            }

            return albumDAO.insertarAlbumes(albumes);
        } catch (PersistenciaException ex) {
            throw new NegocioException("Error al registrar los álbumes masivamente.", ex);
        }
    }

    private void validarAlbum(AlbumEntidad album) throws NegocioException {

        if (album == null || album.getNombre() == null || album.getNombre().isBlank() || album.getIdArtista() == null || album.getFechaLanzamiento() == null || album.getGeneroMusical() == null) {

            throw new NegocioException("Completa los datos del album.");
        }
    }
}
