package cl.duoc.serviciodigitalizacion.dao;

import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;

import java.util.List;

public interface IDigitalizacionDao {

    List<TrabajoDigitalizacion> listarTodos() throws PersistenciaException;


    void insertar(TrabajoDigitalizacion digi) throws PersistenciaException;


    void actualizar(TrabajoDigitalizacion digitalizacion) throws PersistenciaException;


    void eliminar(int id) throws PersistenciaException;

}
