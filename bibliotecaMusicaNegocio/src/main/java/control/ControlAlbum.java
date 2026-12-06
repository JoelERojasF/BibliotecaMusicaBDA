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

    private void validarAlbum(AlbumEntidad album) throws NegocioException {

        if (album == null || album.getNombre() == null || album.getNombre().isBlank() || album.getIdArtista() == null || album.getFechaLanzamiento() == null || album.getGeneroMusical() == null) {

            throw new NegocioException("Completa los datos del album.");
        }
    }
}
