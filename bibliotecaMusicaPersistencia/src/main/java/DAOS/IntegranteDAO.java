/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.ArtistaEntidad;
import Entidades.IntegranteEntidad;
import Exception.PersistenciaException;
import Interfaces.IIntegranteDAO;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class IntegranteDAO implements IIntegranteDAO{
    
    private final IConexion conexion;
    private ArtistaDAO artistaDao;

    public IntegranteDAO(IConexion conexion) {
        this.conexion = conexion;
        artistaDao = new ArtistaDAO(conexion);
    }

    @Override
    public IntegranteEntidad insertarIntegrante(ObjectId idArtista, IntegranteEntidad Integrante) throws PersistenciaException {
        try{
            ArtistaEntidad artista = artistaDao.buscarArtista(idArtista);
            List<IntegranteEntidad> lista = artista.getIntegrantes();
            lista.add(Integrante);
            artista.setIntegrantes(lista);
            artistaDao.actualizarArtista(artista);
            return Integrante;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public IntegranteEntidad actualizarIntegrante(ObjectId idArtista, IntegranteEntidad Integrante) throws PersistenciaException {
        try {
            ArtistaEntidad artista = artistaDao.buscarArtista(idArtista);
            List<IntegranteEntidad> lista = artista.getIntegrantes();
            for(int i=0; i < lista.size(); i++){
                if(lista.get(i).getId().equals(Integrante.getId())){
                    lista.set(i, Integrante);
                }
            }
            artista.setIntegrantes(lista);
            artistaDao.actualizarArtista(artista);
            return Integrante;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public IntegranteEntidad buscarIntegrante(ObjectId idArtista, ObjectId id) throws PersistenciaException {
        try {
            ArtistaEntidad artista = artistaDao.buscarArtista(idArtista);
            List<IntegranteEntidad> lista = artista.getIntegrantes();
            IntegranteEntidad integrante = null;
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i).getId().equals(id)) {
                    integrante = lista.get(i);
                }
            }
            return integrante;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public IntegranteEntidad eliminarIntegrante(ObjectId idArtista, ObjectId id) throws PersistenciaException {
        try {
            ArtistaEntidad artista = artistaDao.buscarArtista(idArtista);
            List<IntegranteEntidad> lista = artista.getIntegrantes();
            List<IntegranteEntidad> listaNueva= new ArrayList<>();
            IntegranteEntidad integrante = null;
            for (int i = 0; i < lista.size(); i++) {
                if (!lista.get(i).getId().equals(id)) {
                    listaNueva.add(lista.get(i));
                }else{
                    integrante = lista.get(i);
                }
            }
            artista.setIntegrantes(listaNueva);
            artistaDao.actualizarArtista(artista);
            return integrante;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<IntegranteEntidad> listarIntegrantes(ObjectId idArtista) throws PersistenciaException {
        try {
            ArtistaEntidad artista = artistaDao.buscarArtista(idArtista);
            List<IntegranteEntidad> lista = artista.getIntegrantes();
            return lista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }
    
}
