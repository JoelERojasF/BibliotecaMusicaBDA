/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.FavoritoEntidad;
import Entidades.UsuarioEntidad;
import Exception.PersistenciaException;
import Interfaces.IFavoritoDAO;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class FavoritoDAO implements IFavoritoDAO{
    private final IConexion conexion;
    private UsuarioDAO usuarioDao;

    public FavoritoDAO(IConexion conexion) {
        this.conexion = conexion;
        usuarioDao = new UsuarioDAO(conexion);
    }

    @Override
    public FavoritoEntidad insertarFavorito(ObjectId idUsuario, FavoritoEntidad Favorito) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<FavoritoEntidad> lista = usuario.getListaFavoritos();
            lista.add(Favorito);
            usuario.setListaFavoritos(lista);
            usuarioDao.actualizarUsuario(usuario);
            return Favorito;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public FavoritoEntidad actualizarFavorito(ObjectId idUsuario, FavoritoEntidad Favorito) throws PersistenciaException {
        try {
           UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
           List<FavoritoEntidad> lista = usuario.getListaFavoritos();
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i).getId().equals(Favorito.getId())) {
                    lista.set(i, Favorito);
                }
            }
            usuario.setListaFavoritos(lista);
            usuarioDao.actualizarUsuario(usuario);
            return Favorito;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public FavoritoEntidad buscarFavorito(ObjectId idUsuario, ObjectId id) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<FavoritoEntidad> lista = usuario.getListaFavoritos();
            FavoritoEntidad favorito = null;
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i).getId().equals(id)) {
                    favorito = lista.get(i);
                }
            }
            return favorito;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public FavoritoEntidad eliminarFavorito(ObjectId idUsuario, ObjectId id) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<FavoritoEntidad> lista = usuario.getListaFavoritos();
            List<FavoritoEntidad> listaNueva = new ArrayList<>();
            FavoritoEntidad favorito = null;
            for (int i = 0; i < lista.size(); i++) {
                if (!lista.get(i).getId().equals(id)) {
                    listaNueva.add(lista.get(i));
                } else {
                    favorito = lista.get(i);
                }
            }
            usuario.setListaFavoritos(listaNueva);
            usuarioDao.actualizarUsuario(usuario);
            return favorito;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<FavoritoEntidad> listarFavoritos(ObjectId idUsuario) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<FavoritoEntidad> lista = usuario.getListaFavoritos();
            return lista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }
    
    
}
