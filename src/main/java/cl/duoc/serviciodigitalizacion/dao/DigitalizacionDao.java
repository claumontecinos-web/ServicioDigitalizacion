package cl.duoc.serviciodigitalizacion.dao;

import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;

import java.sql.SQLException;
import java.util.List;

public interface DigitalizacionDao {
    List<TrabajoDigitalizacion> listarTodos() throws PersistenciaException, SQLException;

    void insertar(TrabajoDigitalizacion trabajoDigitalizacion) throws PersistenciaException, SQLException;

    void actualizar(TrabajoDigitalizacion trabajoDigitalizacion) throws PersistenciaException,SQLException;

    void eliminar(int id) throws PersistenciaException;
}
