/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import DAOS.UsuarioDAO;
import DAOS.FavoritoDAO;
import DAOS.ListaNegraDAO;
import DAOS.ArtistaDAO;
import DAOS.AlbumDAO;
import DAOS.CacnionDAO;
import Conexion.Conexion;
import Conexion.IConexion;
import Interfaces.IUsuarioDAO;
import Interfaces.IFavoritoDAO;
import Interfaces.IListaNegraDAO;
import Interfaces.IArtistaDAO;
import Interfaces.IAlbumDAO;
import Interfaces.ICancionDAO;
import Entidades.UsuarioEntidad;
import Entidades.FavoritoEntidad;
import Enums.GeneroMusicalEnum;
import Enums.TipoFavoritoEnum;
import Exception.NegocioException;
import Exception.PersistenciaException;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.time.LocalDateTime;
import java.time.Clock;
import java.nio.charset.StandardCharsets;
import org.bson.types.ObjectId;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author urias
 */
public class ControlUsuario {

    private final IUsuarioDAO usuarioDAO;
    private final IFavoritoDAO favoritoDAO;
    private final IListaNegraDAO listaNegraDAO;
    private final IArtistaDAO artistaDAO;
    private final IAlbumDAO albumDAO;
    private final ICancionDAO cancionDAO;

    public ControlUsuario() {

        IConexion conexion = new Conexion();

        usuarioDAO = new UsuarioDAO(conexion);
        favoritoDAO = new FavoritoDAO(conexion);
        listaNegraDAO = new ListaNegraDAO(conexion);
        artistaDAO = new ArtistaDAO(conexion);
        albumDAO = new AlbumDAO(conexion);
        cancionDAO = new CacnionDAO(conexion);
    }

    public UsuarioEntidad registrarUsuario(
            UsuarioEntidad usuario)
            throws NegocioException {

        if (usuario == null) {
            throw new NegocioException("El usuario es obligatorio.");
        }

        if (usuario.getNombre() == null
                || usuario.getNombre().isBlank()) {

            throw new NegocioException("El nombre es obligatorio.");
        }

        if (usuario.getCorreo() == null
                || !valCorreo(usuario.getCorreo())) {

            throw new NegocioException("El correo no es valido.");
        }

        valContrasena(usuario.getContrasena());
        
        String nombre = usuario.getNombre()
                .trim().toLowerCase(Locale.ROOT);
        
        if (buscarPorNombre(nombre) != null) {

            throw new NegocioException("El nombre ya esta registrado.");
        }

        String correo = usuario.getCorreo()
                .trim().toLowerCase(Locale.ROOT);

        if (buscarPorCorreo(correo) != null) {

            throw new NegocioException("El correo ya esta registrado.");
        }

        usuario.setId(new ObjectId());
        usuario.setNombre(usuario.getNombre().trim());
        usuario.setCorreo(correo);

        usuario.setContrasena(
                BCrypt.hashpw(
                        usuario.getContrasena(),
                        BCrypt.gensalt(12)
                )
        );

        usuario.setListaFavoritos(new ArrayList<>());
        usuario.setListaNegra(new ArrayList<>());

        try {

            return usuarioDAO.insertarUsuario(usuario);

        } catch (PersistenciaException e) {

            throw new NegocioException("No se pudo registrar el usuario.", e);
        }
    }

    public UsuarioEntidad buscarPorCorreo(String correo) throws NegocioException {

        if (correo == null || correo.isBlank()) {
            return null;
        }

        try {

            for (UsuarioEntidad usuario
                    : usuarioDAO.listarUsuarios()) {

                if (correo.trim().equalsIgnoreCase(
                        usuario.getCorreo())) {
                    return usuario;
                }
            }

            return null;

        } catch (PersistenciaException e) {
            throw new NegocioException("Error al consultar usuarios.", e);
        }
    }
    
    public UsuarioEntidad buscarPorNombre(String nombre) throws NegocioException{
        if (nombre == null || nombre.isBlank()) {
            return null;
        }

        try {

            for (UsuarioEntidad usuario
                    : usuarioDAO.listarUsuarios()) {

                if (nombre.trim().equalsIgnoreCase(
                        usuario.getNombre())) {
                    return usuario;
                }
            }

            return null;

        } catch (PersistenciaException e) {
            throw new NegocioException("Error al consultar usuarios.", e);
        }
    }

    public UsuarioEntidad iniciarSesion(String nombre, String contrasena) throws NegocioException {

        UsuarioEntidad usuario = buscarPorNombre(nombre);

        if (usuario == null || contrasena == null || usuario.getContrasena() == null) {

            throw new NegocioException("nombre o contrasena incorrectos.");
        }

        try {

            if (BCrypt.checkpw(contrasena, usuario.getContrasena())) {
                return usuario;
            }

        } catch (IllegalArgumentException e) {
            throw new NegocioException("La cuenta requiere actualizar su contrasena.");
        }

        throw new NegocioException("nombre o contrasena incorrectos.");
    }

    public UsuarioEntidad buscarUsuario(ObjectId id) throws NegocioException {

        try {
            return usuarioDAO.buscarUsuario(id);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al buscar usuario.", e);
        }
    }

    public UsuarioEntidad actualizarPerfil(ObjectId idUsuario, String nombre, String fotoPerfilUrl, String correo) throws NegocioException {

        if (nombre == null || nombre.isBlank()) {
            throw new NegocioException("El nombre es obligatorio.");
        }
        
        if (correo == null || correo.isBlank()) {
            throw new NegocioException("El correo es obligatorio.");
        }

        UsuarioEntidad usuario = buscarUsuario(idUsuario);

        if (usuario == null) {
            throw new NegocioException("El usuario no existe.");
        }
        
        if(buscarPorNombre(nombre) != null && !buscarPorNombre(nombre).getId().equals( usuario.getId())){
            throw new NegocioException("Error: el nombre ya le pertenece a otro usuario.");
        }
        
        if(!valCorreo(correo)){
            throw new NegocioException("Error: el correo es invalido.");
        }
        
        if(buscarPorCorreo(correo) != null && !buscarPorCorreo(correo).getId().equals(usuario.getId())){
            throw new NegocioException("Error: el correo ya le pertenece a otro usuario.");
        }
        

        usuario.setNombre(nombre.trim());
        usuario.setFotoPerfilUrl(fotoPerfilUrl);
        usuario.setCorreo(correo.trim());

        try {
            return usuarioDAO.actualizarUsuario(usuario);

        } catch (PersistenciaException e) {
            throw new NegocioException("Error al actualizar el perfil.", e);
        }
    }

    public FavoritoEntidad agregarFavorito(ObjectId idUsuario, TipoFavoritoEnum tipo, ObjectId idItem) throws NegocioException {

        if (idUsuario == null || tipo == null || idItem == null) {
            throw new NegocioException("Datos del favorito incompletos.");
        }

        if (buscarUsuario(idUsuario) == null) {
            throw new NegocioException("El usuario no existe.");
        }

        try {

            for (FavoritoEntidad favorito : favoritoDAO.listarFavoritos(idUsuario)) {

                if (idItem.equals(favorito.getIdItem()) && tipo == favorito.getTipo()) {
                    throw new NegocioException("El elemento ya esta en favoritos.");
                }
            }

            GeneroMusicalEnum genero = obtenerGenero(tipo, idItem);

            FavoritoEntidad favorito = new FavoritoEntidad();

            favorito.setId(new ObjectId());
            favorito.setTipo(tipo);
            favorito.setIdItem(idItem);
            favorito.setGeneroMusical(genero);

            favorito.setFechaHoraAgregado(LocalDateTime.now(Clock.systemUTC()));

            return favoritoDAO.insertarFavorito(idUsuario, favorito);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al agregar favorito.", e);
        }
    }

    private GeneroMusicalEnum obtenerGenero(TipoFavoritoEnum tipo, ObjectId id) throws PersistenciaException, NegocioException {

        switch (tipo) {

            case ARTISTA:
                var artista = artistaDAO.buscarArtista(id);

                if (artista != null) {
                    return artista.getGeneroMusical();
                }
                break;

            case ALBUM:
                var album = albumDAO.buscarAlbum(id);

                if (album != null) {
                    return album.getGeneroMusical();
                }
                break;

            case CANCION:
                var cancion = cancionDAO.buscarCancion(id);

                if (cancion != null) {
                    return cancion.getGeneroMusical();
                }
                break;
        }

        throw new NegocioException("El elemento seleccionado no existe.");
    }

    public FavoritoEntidad eliminarFavorito(ObjectId idUsuario, ObjectId idFavorito) throws NegocioException {

        try {

            return favoritoDAO.eliminarFavorito(idUsuario, idFavorito);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al eliminar favorito.", e);
        }
    }

    public List<FavoritoEntidad> consultarFavoritos(ObjectId idUsuario) throws NegocioException {

        try {

            return favoritoDAO.listarFavoritos(idUsuario);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al consultar favoritos.", e);
        }
    }

    public GeneroMusicalEnum bloquearGenero(ObjectId idUsuario, GeneroMusicalEnum genero) throws NegocioException {

        if (idUsuario == null || genero == null) {

            throw new NegocioException("Selecciona un genero valido.");
        }

        try {

            if (Boolean.TRUE.equals(listaNegraDAO.buscarBloqueado(idUsuario, genero))) {

                throw new NegocioException("El genero ya esta bloqueado.");
            }

            return listaNegraDAO.insertarBloqueado(idUsuario, genero);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al bloquear genero.", e);
        }
    }

    public boolean desbloquearGenero(ObjectId idUsuario, GeneroMusicalEnum genero) throws NegocioException {

        try {

            return Boolean.TRUE.equals(listaNegraDAO.eliminarBloqueado(idUsuario, genero));

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al desbloquear genero.", e);
        }
    }

    public List<GeneroMusicalEnum> consultarBloqueados(ObjectId idUsuario) throws NegocioException {

        try {

            return listaNegraDAO.listarBloqueados(idUsuario);

        } catch (PersistenciaException e) {

            throw new NegocioException("Error al consultar generos bloqueados.", e);
        }
    }

    private boolean valCorreo(String correo) {
        return correo.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private void valContrasena(String contrasena) throws NegocioException {

        if (contrasena == null || contrasena.length() < 8 || contrasena.getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new NegocioException("La contrasena debe tener al menos 8 " + "caracteres y no superar 72 bytes.");
        }
    }
    
    

}
