/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package newpackage;

import Conexion.Conexion;
import Conexion.IConexion;
import DAOS.IntegranteDAO;
import DAOS.UsuarioDAO;
import Entidades.IntegranteEntidad;
import Entidades.UsuarioEntidad;
import Enums.GeneroMusicalEnum;
import Exception.PersistenciaException;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws PersistenciaException {
        // TODO code application logic here
//        IConexion conexion = new Conexion();
//        UsuarioDAO UDAO = new UsuarioDAO(conexion);
//        IntegranteDAO IDAO = new IntegranteDAO(conexion);
//        IntegranteEntidad integrante1 = IDAO.buscarIntegrante(new ObjectId("6b14db06109d9fd5cb4417a3"), new ObjectId("6b14db06109d9fd5cb441785"));
//        integrante1.setNombreCompleto("Miguel angel Urias Espinoza");
//        IDAO.actualizarIntegrante(new ObjectId("6b14db06109d9fd5cb4417a3"), integrante1);
//        UsuarioEntidad usuario1 = new UsuarioEntidad("prueba1", "1234", "prueba@ejemplo.com");
////        UDAO.insertarUsuario(usuario1);
//        List<GeneroMusicalEnum> listaNegra1 = new ArrayList<>();
//        listaNegra1.add(GeneroMusicalEnum.RB);
//        usuario1 = UDAO.buscarUsuario(new ObjectId("6b14a6cc7cc77f6b29d6e4c9"));
//        usuario1.setFotoPerfilUrl("/imagenes/usuarios/foto1.jpg");
//        usuario1.setListaNegra(listaNegra1);
//        usuario1.setNombre("prueba01");
//        UDAO.actualizarUsuario(usuario1);
    }
    
}
