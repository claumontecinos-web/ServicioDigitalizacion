package cl.duoc.serviciodigitalizacion.dao;

import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;

import java.util.List;

public interface IDigitalizacionDao {
    List<TrabajoDigitalizacion> listarTodos() throws PersistenciaException;

    void insertar(TrabajoDigitalizacion trabajoDigitalizacion) throws PersistenciaException;

    void actualizar(TrabajoDigitalizacion trabajoDigitalizacion) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}
