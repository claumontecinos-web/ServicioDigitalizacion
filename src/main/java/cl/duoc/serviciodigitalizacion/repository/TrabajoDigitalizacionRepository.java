package cl.duoc.serviciodigitalizacion.repository;

import cl.duoc.serviciodigitalizacion.dao.IDigitalizacionDao;
import cl.duoc.serviciodigitalizacion.dao.DigitalizacionDaoImp;
import cl.duoc.serviciodigitalizacion.dao.PersistenciaException;
import cl.duoc.serviciodigitalizacion.model.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrabajoDigitalizacionRepository {
    private static final DigitalizacionDaoImp dao = new DigitalizacionDaoImp();

    private static final List<TrabajoDigitalizacion> listaTrabajosDigitalizacion = new ArrayList<>();

    private static TrabajoDigitalizacion seleccionado ;

    public TrabajoDigitalizacionRepository() {
    }
    public static List<TrabajoDigitalizacion> getTrabajosDigitalizacion() throws PersistenciaException{
        cargarDigitalizacionesBD();
        return listaTrabajosDigitalizacion;
    }

    public static void cargarDigitalizacionesBD() throws PersistenciaException{
        listaTrabajosDigitalizacion.clear();
        listaTrabajosDigitalizacion.addAll(dao.listarTodos());
    }

    public static void guardarNuevoTrabajo(TrabajoDigitalizacion nuevo) throws PersistenciaException {
        for(TrabajoDigitalizacion dig : listaTrabajosDigitalizacion){
            if(nuevo.getCodigo().equalsIgnoreCase(dig.getCodigo())){
                throw new IllegalArgumentException("codigo ya registrado");
            }
        }
        dao.insertar(nuevo);
    }

    public static void actualizarTrabajo(TrabajoDigitalizacion actualizado) throws PersistenciaException {
        dao.actualizar(actualizado);
    }

    public static void eliminar(TrabajoDigitalizacion selecionado) throws PersistenciaException{
        dao.eliminar(selecionado.getId());}

    public static List<TrabajoDigitalizacion> buscarPorInstitucion(String institucion){
        List<TrabajoDigitalizacion> encontrados = new ArrayList<>();
        for(TrabajoDigitalizacion dig: listaTrabajosDigitalizacion){
            if(dig.getNombreInstitucion().equalsIgnoreCase(institucion)){
                encontrados.add(dig);
            }
        }
        if (encontrados.isEmpty()){
            throw new IllegalArgumentException("no se encontraron instituciones con ese nombre");
        }
        return encontrados;
    }

    public static TrabajoDigitalizacion getSeleccionado() {
        return seleccionado;
    }

    public static void setSeleccionado(TrabajoDigitalizacion seleccionado) {
        TrabajoDigitalizacionRepository.seleccionado = seleccionado;
    }


}
