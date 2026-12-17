package cl.duoc.serviciodigitalizacion.repository;

import cl.duoc.serviciodigitalizacion.dao.DigitalizacionDao;
import cl.duoc.serviciodigitalizacion.dao.PersistenciaException;
import cl.duoc.serviciodigitalizacion.model.Plano;
import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrabajoDigitalizacionRepository {
    private static final DigitalizacionDao dao = new DigitalizacionDao();
    private static final List<TrabajoDigitalizacion> listaTrabajosDigitalizacion = new ArrayList<>();

    private static TrabajoDigitalizacion seleccionado ;

    public TrabajoDigitalizacionRepository() {
    }

    public static List<TrabajoDigitalizacion> getTrabajosDigitalizacion() throws PersistenciaException{

        listaTrabajosDigitalizacion.clear();
        cargarDigitalizaciones();
        return listaTrabajosDigitalizacion;
    }

    public static void cargarDigitalizaciones() throws PersistenciaException {
        listaTrabajosDigitalizacion.addAll(dao.listarTodos());
    }

    public static void guardarNuevoTrabajo(TrabajoDigitalizacion nuevo) throws SQLException {
        int docCon = 0;
        int fotoCon = 0;
        int plaCon = 0;
        int instCon = 0;

        for(TrabajoDigitalizacion dig : listaTrabajosDigitalizacion){
            if(nuevo.getCodigo().equalsIgnoreCase(dig.getCodigo())){
                throw new IllegalArgumentException("codigo ya registrado");
            }
        }

        for(TrabajoDigitalizacion dig : listaTrabajosDigitalizacion) {
            if (dig instanceof DocEncuadernado && !dig.getEstado().equals("Cerrado")){
                docCon += 1;
            }
            else if (dig instanceof Fotografia && !dig.getEstado().equals("Cerrado")){
                fotoCon += 1;
            }else if(dig instanceof Plano && !dig.getEstado().equals("Cerrado")){
                plaCon += 1;
            }
        }

        if(nuevo instanceof DocEncuadernado)
            if(docCon >= 8)
                throw new IllegalArgumentException("solo se pueden tener hasta 8 trabajos de documentos registrados activos");
        if(nuevo instanceof Fotografia)
            if (fotoCon >= 8)
                throw new IllegalArgumentException("solo se pueden tener hasta 8 trabajos de fotografia registrados activos");

        if(nuevo instanceof  Plano)
            if (plaCon >= 8)
                throw new IllegalArgumentException("solo se pueden tener hasta 8 trabajos de plano registrados activos");

        dao.insertar(nuevo);
    }

    public static void actualizarTrabajo(TrabajoDigitalizacion actualizado) throws SQLException {
        dao.actualizar(actualizado);
    }

    public static TrabajoDigitalizacion getSeleccionado() {
        return seleccionado;
    }

    public static void setSeleccionado(TrabajoDigitalizacion seleccionado) {
        TrabajoDigitalizacionRepository.seleccionado = seleccionado;
    }

    public static void eliminar(TrabajoDigitalizacion selecionado){
        dao.eliminar(selecionado.getId());
    }
}
