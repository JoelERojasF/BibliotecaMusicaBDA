/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Conexion.Conexion;
import Conexion.IConexion;
import DAOS.CacnionDAO;
import DAOS.AlbumDAO;
import Entidades.CancionEntidad;
import Enums.GeneroMusicalEnum;
import Interfaces.ICancionDAO;
import Interfaces.IAlbumDAO;
import Exception.NegocioException;
import Exception.PersistenciaException;
import org.bson.types.ObjectId;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import Entidades.AlbumEntidad;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author urias
 */
public class ControlCancion {

    private final ICancionDAO cancionDAO;
    private final IAlbumDAO albumDAO;

    public ControlCancion() {
        IConexion conexion = new Conexion();
        cancionDAO = new CacnionDAO(conexion);
        albumDAO = new AlbumDAO(conexion);
    }

    public CancionEntidad registrarCancion(CancionEntidad cancion) throws NegocioException {
        validarCancion(cancion);

        try {

            if (albumDAO.buscarAlbum(cancion.getIdAlbum()) == null) {

                throw new NegocioException("El album seleccionado no existe.");
            }

            cancion.setId(new ObjectId());

            return cancionDAO.insertarCancion(cancion);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al registrar cancion.", e);
        }
    }

    public List<CancionEntidad> consultarCanciones() throws NegocioException {

        try {

            return cancionDAO.listarCanciones();

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al consultar canciones.", e);
        }
    }

    public CancionEntidad buscarCancion(ObjectId id) throws NegocioException {

        try {

            return cancionDAO.buscarCancion(id);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al buscar cancion.", e);
        }
    }

    public List<CancionEntidad> buscarPorTitulo(String titulo) throws NegocioException {
        List<CancionEntidad> encontradas = new ArrayList<>();

        if (titulo == null || titulo.trim().isEmpty()) {
            return encontradas;
        }

        String busqueda = titulo.trim().toLowerCase();
        List<CancionEntidad> canciones = consultarCanciones();

        for (CancionEntidad cancion : canciones) {
            if (cancion.getTitulo() != null && cancion.getTitulo().toLowerCase().contains(busqueda)) {
                encontradas.add(cancion);
            }
        }

        return encontradas;
    }

    public List<CancionEntidad> consultarPorAlbum(ObjectId idAlbum) throws NegocioException {
        List<CancionEntidad> resultado = new ArrayList<>();

        if (idAlbum == null) {
            return resultado;
        }

        List<CancionEntidad> canciones = consultarCanciones();

        for (CancionEntidad cancion : canciones) {
            if (cancion.getIdAlbum() != null && cancion.getIdAlbum().equals(idAlbum)) {
                resultado.add(cancion);
            }
        }

        resultado.sort((c1, c2) -> {
            if (c1.getNumeroPista() == null) {
                return 1;
            }
            if (c2.getNumeroPista() == null) {
                return -1;
            }
            return c1.getNumeroPista().compareTo(c2.getNumeroPista());
        });

        return resultado;
    }

    public List<CancionEntidad> consultarPorGenero(GeneroMusicalEnum genero) throws NegocioException {
        List<CancionEntidad> canciones = consultarCanciones();
        List<CancionEntidad> resultado = new ArrayList<>();

        for (CancionEntidad cancion : canciones) {
            if (cancion.getGeneroMusical() == genero) {
                resultado.add(cancion);
            }
        }

        return resultado;
    }

    public CancionEntidad actualizarCancion(CancionEntidad cancion) throws NegocioException {
        validarCancion(cancion);

        if (cancion.getId() == null) {

            throw new NegocioException("La cancion no tiene identificador.");
        }

        try {

            if (albumDAO.buscarAlbum(cancion.getIdAlbum()) == null) {

                throw new NegocioException("El album no existe.");
            }

            return cancionDAO.actualizarCancion(cancion);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al actualizar cancion.", e);
        }
    }

    public String formatearDuracion(Integer segundos) {
        if (segundos == null || segundos < 0) {
            return "0:00";
        }

        int minutos = segundos / 60;
        int restoSegundos = segundos % 60;

        if (restoSegundos < 10) {
            return minutos + ":0" + restoSegundos;
        }

        return minutos + ":" + restoSegundos;
    }

    public List<CancionEntidad> registrarCancionesMasivamente(List<CancionEntidad> canciones, List<AlbumEntidad> albumes) throws NegocioException {
        if (albumes == null || albumes.isEmpty()) {
            throw new NegocioException("Primero deben estar registrados los álbumes.");
        }

        if (canciones == null || canciones.isEmpty()) {
            throw new NegocioException("No hay canciones para registrar.");
        }

        Map<ObjectId, Integer> cantidadPorAlbum = new HashMap<>();

        try {
            
            for (AlbumEntidad album : albumes) {
                if (album == null || album.getId() == null) {
                    throw new NegocioException("Hay un álbum sin identificador.");
                }

                ObjectId idAlbum = album.getId();
                AlbumEntidad albumEncontrado = albumDAO.buscarAlbum(idAlbum);

                if (albumEncontrado == null) {
                    throw new NegocioException("No se encontró un álbum de la lista en la base de datos.");
                }

                cantidadPorAlbum.put(idAlbum, 0);
            }

            
            for (CancionEntidad cancion : canciones) {
                validarCancion(cancion);

                ObjectId idAlbum = cancion.getIdAlbum();

                if (idAlbum == null || !cantidadPorAlbum.containsKey(idAlbum)) {
                    throw new NegocioException("Una canción está asociada a un álbum que no está en la lista.");
                }

                int cantidadActual = cantidadPorAlbum.get(idAlbum);
                cantidadPorAlbum.put(idAlbum, cantidadActual + 1);

                cancion.setId(new ObjectId());
            }

            
            for (Map.Entry<ObjectId, Integer> entrada : cantidadPorAlbum.entrySet()) {
                if (entrada.getValue() < 3) {
                    throw new NegocioException("Cada álbum debe tener al menos tres canciones.");
                }
            }

            return cancionDAO.insertarCanciones(canciones);
        } catch (PersistenciaException ex) {
            throw new NegocioException("Error al registrar las canciones masivamente.", ex);
        }
    }

    private void validarCancion(CancionEntidad cancion) throws NegocioException {
        if (cancion == null) {
            throw new NegocioException("Completa correctamente los datos de la cancion.");
        }

        if (cancion.getTitulo() == null || cancion.getTitulo().trim().isEmpty()) {
            throw new NegocioException("Completa correctamente los datos de la cancion.");
        }

        if (cancion.getIdAlbum() == null || cancion.getGeneroMusical() == null) {
            throw new NegocioException("Completa correctamente los datos de la cancion.");
        }

        if (cancion.getSegundosDuracion() == null || cancion.getSegundosDuracion() <= 0) {
            throw new NegocioException("Completa correctamente los datos de la cancion.");
        }

        if (cancion.getNumeroPista() == null || cancion.getNumeroPista() <= 0) {
            throw new NegocioException("Completa correctamente los datos de la cancion.");
        }
    }
}
