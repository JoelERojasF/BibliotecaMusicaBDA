/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.IntegranteEntidad;
import Exception.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author le0jx
 */
public interface IIntegranteDAO {
    public IntegranteEntidad insertarIntegrante(ObjectId idArtista, IntegranteEntidad Integrante) throws PersistenciaException;

    public IntegranteEntidad actualizarIntegrante(ObjectId idArtista, IntegranteEntidad Integrante) throws PersistenciaException;

    public IntegranteEntidad buscarIntegrante(ObjectId idArtista, ObjectId id) throws PersistenciaException;

    public IntegranteEntidad eliminarIntegrante(ObjectId idArtista, ObjectId id) throws PersistenciaException;

    public List<IntegranteEntidad> listarIntegrantes(ObjectId idArtista) throws PersistenciaException;
}
