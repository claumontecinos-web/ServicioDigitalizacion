package cl.duoc.serviciodigitalizacion.repository;

import cl.duoc.serviciodigitalizacion.dao.DigitalizacionDao;
import cl.duoc.serviciodigitalizacion.model.Digitalizacion;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DigitalizacionRepository {
    private static DigitalizacionDao dao = new DigitalizacionDao();
    private static List<Digitalizacion> listaDigitalizaciones = new ArrayList<>();

    public DigitalizacionRepository() {
    }

    public static List<Digitalizacion> getDigitalizaciones(){
        if(listaDigitalizaciones.isEmpty())
            cargarDigitalizaciones();
        return listaDigitalizaciones;
    }

    public static void cargarDigitalizaciones() {
        try {
            listaDigitalizaciones.addAll(dao.listarTodos());
        }catch (IllegalArgumentException e ){
            throw new IllegalArgumentException("al intentar cargar los datos a la lista");
        }
    }

    public static void guardarNuevo(Digitalizacion nuevo) throws SQLException {
        int docCon = 0;
        int fotoCon = 0;
        int instCon = 0;
        for(Digitalizacion dig : listaDigitalizaciones) {
            if (dig instanceof DocEncuadernado && !dig.getEstado().equals("Cerrado"))
                docCon += 1;
            else if (dig instanceof Fotografia && !dig.getEstado().equals("Cerrado"))
                fotoCon += 1;

        }
        if(nuevo instanceof DocEncuadernado)
            if(docCon >= 8)
                throw new IllegalArgumentException("solo se pueden tener hasta 8 trabajos de documentos registrados activos");
        if(nuevo instanceof Fotografia)
            if (fotoCon >= 8)
                throw new IllegalArgumentException("solo se pueden tener hasta 8 trabajos de fotografia registrados activos");
        dao.insertar(nuevo);
        listaDigitalizaciones.add(nuevo);
    }

    public static void eliminar(Digitalizacion selecionado){
        dao.eliminar(selecionado.getId());
        listaDigitalizaciones.remove(selecionado);
    }
}
