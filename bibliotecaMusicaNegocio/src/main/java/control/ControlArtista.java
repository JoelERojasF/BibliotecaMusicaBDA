/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import Conexion.Conexion;
import Conexion.IConexion;
import DAOS.ArtistaDAO;
import DAOS.IntegranteDAO;
import Entidades.ArtistaEntidad;
import Entidades.IntegranteEntidad;
import Enums.GeneroMusicalEnum;
import Enums.TipoArtistaEnum;
import Interfaces.IArtistaDAO;
import Interfaces.IIntegranteDAO;
import Exception.NegocioException;
import Exception.PersistenciaException;
import org.bson.types.ObjectId;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.time.LocalDate;

/**
 *
 * @author urias
 */
public class ControlArtista {

    private final IArtistaDAO artistaDAO;
    private final IIntegranteDAO integranteDAO;

    public ControlArtista() {

        IConexion conexion = new Conexion();

        artistaDAO = new ArtistaDAO(conexion);
        integranteDAO = new IntegranteDAO(conexion);
    }

    public ArtistaEntidad registrarArtista(ArtistaEntidad artista) throws NegocioException {

        valArtista(artista);

        artista.setId(new ObjectId());

        if (artista.getIntegrantes() == null) {
            artista.setIntegrantes(new ArrayList<>());
        }

        if (artista.getTipo() == TipoArtistaEnum.SOLISTA && !artista.getIntegrantes().isEmpty()) {
            throw new NegocioException("Un solista no puede tener integrantes.");
        }

        for (IntegranteEntidad integrante : artista.getIntegrantes()) {
            validarIntegrante(integrante);
            integrante.setId(new ObjectId());
        }

        try {

            return artistaDAO.insertarArtista(artista);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al registrar artista.", e);
        }
    }

    public List<ArtistaEntidad> consultarArtistas() throws NegocioException {

        try {

            return artistaDAO.listarArtistas();

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al consultar artistas.", e);
        }
    }

    public ArtistaEntidad buscarArtista(ObjectId id) throws NegocioException {

        try {

            return artistaDAO.buscarArtista(id);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al buscar artista.", e);
        }
    }

    public List<ArtistaEntidad> buscarPorNombre(String nombre) throws NegocioException {

        if (nombre == null || nombre.isBlank()) {
            return new ArrayList<>();
        }

        String texto = nombre.trim().toLowerCase(Locale.ROOT);

        return consultarArtistas().stream().filter(a -> a.getNombre() != null && a.getNombre().toLowerCase(Locale.ROOT).contains(texto)).toList();
    }

    public List<ArtistaEntidad> consultarSolistas() throws NegocioException {
        List<ArtistaEntidad> todos = consultarArtistas();
        List<ArtistaEntidad> solistas = new ArrayList<>();

        for (ArtistaEntidad artista : todos) {
            if (artista.getTipo() == TipoArtistaEnum.SOLISTA) {
                solistas.add(artista);
            }
        }

        return solistas;
    }

    public List<ArtistaEntidad> consultarBandas() throws NegocioException {
        List<ArtistaEntidad> todos = consultarArtistas();
        List<ArtistaEntidad> bandas = new ArrayList<>();

        for (ArtistaEntidad artista : todos) {
            if (artista.getTipo() == TipoArtistaEnum.BANDA) {
                bandas.add(artista);
            }
        }

        return bandas;
    }

    public List<ArtistaEntidad> consultarPorGenero(GeneroMusicalEnum genero) throws NegocioException {
        List<ArtistaEntidad> todos = consultarArtistas();
        List<ArtistaEntidad> resultado = new ArrayList<>();

        for (ArtistaEntidad artista : todos) {
            if (artista.getGeneroMusical() == genero) {
                resultado.add(artista);
            }
        }

        return resultado;
    }

    public ArtistaEntidad actualizarArtista(ArtistaEntidad artista) throws NegocioException {

        valArtista(artista);

        if (artista.getId() == null) {
            throw new NegocioException("El artista no tiene identificador.");
        }

        if (artista.getIntegrantes() == null) {
            artista.setIntegrantes(new ArrayList<>());
        }

        if (artista.getTipo() == TipoArtistaEnum.SOLISTA && !artista.getIntegrantes().isEmpty()) {

            throw new NegocioException("Un solista no puede tener integrantes.");
        }

        for (IntegranteEntidad integrante : artista.getIntegrantes()) {

            validarIntegrante(integrante);

            if (integrante.getId() == null) {
                integrante.setId(new ObjectId());
            }
        }

        try {

            return artistaDAO.actualizarArtista(artista);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al actualizar artista.", e);
        }
    }

    public IntegranteEntidad agregarIntegrante(ObjectId idArtista, IntegranteEntidad integrante) throws NegocioException {

        ArtistaEntidad artista = buscarArtista(idArtista);

        if (artista == null || artista.getTipo() != TipoArtistaEnum.BANDA) {

            throw new NegocioException("Solo las bandas pueden tener integrantes.");
        }

        validarIntegrante(integrante);
        integrante.setId(new ObjectId());
        integrante.setActivo(true);
        integrante.setFechaSalida(null);

        try {

            return integranteDAO.insertarIntegrante(idArtista, integrante);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al agregar integrante.", e);
        }
    }

    public List<IntegranteEntidad> consultarIntegrantes(ObjectId idArtista) throws NegocioException {

        try {

            return integranteDAO.listarIntegrantes(idArtista);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al consultar integrantes.", e);
        }
    }

    public List<IntegranteEntidad> consultarIntegrantesActivos(ObjectId idArtista) throws NegocioException {
        List<IntegranteEntidad> integrantes = consultarIntegrantes(idArtista);
        List<IntegranteEntidad> activos = new ArrayList<>();

        for (IntegranteEntidad integrante : integrantes) {
            if (integrante.getActivo() != null && integrante.getActivo()) {
                activos.add(integrante);
            }
        }

        return activos;
    }

    public IntegranteEntidad darDeBajaIntegrante(ObjectId idArtista, ObjectId idIntegrante) throws NegocioException {

        try {

            IntegranteEntidad integrante = integranteDAO.buscarIntegrante(idArtista, idIntegrante);

            if (integrante == null) {
                throw new NegocioException("El integrante no existe.");
            }

            if (integrante.getFechaIngreso() == null || LocalDate.now().isBefore(integrante.getFechaIngreso())) {

                throw new NegocioException("La fecha de salida no es valida.");
            }

            integrante.setActivo(false);
            integrante.setFechaSalida(LocalDate.now());

            return integranteDAO.actualizarIntegrante(idArtista, integrante);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al dar de baja integrante.", e);
        }
    }

    public List<ArtistaEntidad> registrarArtistasMasivamente(List<ArtistaEntidad> artistas, int integrantesEquipo) throws NegocioException {
        if (integrantesEquipo <= 0) {
            throw new NegocioException("La cantidad de integrantes del equipo debe ser mayor que cero.");
        }

        int cantidadEsperada = 30 * integrantesEquipo;

        if (artistas == null || artistas.size() != cantidadEsperada) {
            throw new NegocioException("Se esperaban " + cantidadEsperada + " artistas para un equipo de " + integrantesEquipo + " integrante(s).");
        }

        int cantidadSolistas = 0;
        int cantidadBandas = 0;

        for (ArtistaEntidad artista : artistas) {
            valArtista(artista);

            if (artista.getImagenURL() == null || artista.getImagenURL().trim().isEmpty()) {
                throw new NegocioException("Todos los artistas deben tener una imagen.");
            }

            List<IntegranteEntidad> integrantes = artista.getIntegrantes();

            if (integrantes == null) {
                integrantes = new ArrayList<>();
                artista.setIntegrantes(integrantes);
            }

            if (artista.getTipo() == TipoArtistaEnum.SOLISTA) {
                cantidadSolistas++;

                if (!integrantes.isEmpty()) {
                    throw new NegocioException("Un solista no puede tener integrantes.");
                }
            } else if (artista.getTipo() == TipoArtistaEnum.BANDA) {
                cantidadBandas++;

                if (integrantes.isEmpty()) {
                    throw new NegocioException("Cada banda debe tener al menos un integrante.");
                }

                for (IntegranteEntidad integrante : integrantes) {
                    validarIntegrante(integrante);
                    integrante.setId(new ObjectId());
                }
            }

            artista.setId(new ObjectId());
        }

        int cantidadPorTipo = cantidadEsperada / 2;

        if (cantidadSolistas != cantidadPorTipo || cantidadBandas != cantidadPorTipo) {
            throw new NegocioException("La carga debe tener " + cantidadPorTipo + " solistas y " + cantidadPorTipo + " bandas.");
        }

        try {
            return artistaDAO.insertarArtistas(artistas);
        } catch (PersistenciaException ex) {
            throw new NegocioException("Error al insertar artistas masivamente.", ex);
        }
    }

    private void valArtista(ArtistaEntidad artista) throws NegocioException {

        if (artista == null || artista.getNombre() == null || artista.getNombre().isBlank() || artista.getGeneroMusical() == null || artista.getTipo() == null) {

            throw new NegocioException("Completa los datos del artista.");
        }
    }

    private void validarIntegrante(IntegranteEntidad integrante) throws NegocioException {

        if (integrante == null || integrante.getNombreCompleto() == null || integrante.getNombreCompleto().isBlank() || integrante.getRol() == null || integrante.getRol().isBlank() || integrante.getFechaIngreso() == null) {

            throw new NegocioException("Completa los datos del integrante.");
        }

        if (integrante.getFechaSalida() != null && integrante.getFechaSalida().isBefore(integrante.getFechaIngreso())) {

            throw new NegocioException("La fecha de salida no es valida.");
        }
    }
}
