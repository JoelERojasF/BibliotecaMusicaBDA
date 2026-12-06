/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAOS;

import Conexion.IConexion;
import Entidades.UsuarioEntidad;
import Enums.GeneroMusicalEnum;
import Exception.PersistenciaException;
import Interfaces.IListaNegraDAO;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class ListaNegraDAO implements IListaNegraDAO {
    private final IConexion conexion;
    private UsuarioDAO usuarioDao;

    public ListaNegraDAO(IConexion conexion) {
        this.conexion = conexion;
        usuarioDao = new UsuarioDAO(conexion);
    }

    @Override
    public GeneroMusicalEnum insertarBloqueado(ObjectId idUsuario, GeneroMusicalEnum bloqueado) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<GeneroMusicalEnum> lista = usuario.getListaNegra();
            lista.add(bloqueado);
            usuario.setListaNegra(lista);
            usuarioDao.actualizarUsuario(usuario);
            return bloqueado;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public Boolean buscarBloqueado(ObjectId idUsuario, GeneroMusicalEnum bloqueado) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<GeneroMusicalEnum> lista = usuario.getListaNegra();
            Boolean encontrado = false;
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i) == bloqueado) {
                    encontrado = true;
                }
            }
            return encontrado;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public Boolean eliminarBloqueado(ObjectId idUsuario, GeneroMusicalEnum bloqueado) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<GeneroMusicalEnum> lista = usuario.getListaNegra();
            List<GeneroMusicalEnum> listaNueva = new ArrayList<>();
            Boolean eliminado = false;
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i) != bloqueado) {
                    listaNueva.add(lista.get(i));
                } else {
                    eliminado = true;
                }
            }
            usuario.setListaNegra(listaNueva);
            usuarioDao.actualizarUsuario(usuario);
            return eliminado;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<GeneroMusicalEnum> listarBloqueados(ObjectId idUsuario) throws PersistenciaException {
        try {
            UsuarioEntidad usuario = usuarioDao.buscarUsuario(idUsuario);
            List<GeneroMusicalEnum> lista = usuario.getListaNegra();
            return lista;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }
    
    
}
