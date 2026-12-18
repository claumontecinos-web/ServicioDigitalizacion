package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
import cl.duoc.serviciodigitalizacion.dao.PersistenciaException;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;
import cl.duoc.serviciodigitalizacion.model.Plano;
import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;
import cl.duoc.serviciodigitalizacion.repository.TrabajoDigitalizacionRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;


import java.time.LocalDate;


public class FormController {

    @FXML Label tituloFormulario;
    @FXML Button btnActualizar;
    @FXML Button btnGuardar;

    @FXML TextField txtCodigo;
    @FXML TextField txtDescripcion;
    @FXML TextField txtFecha;
    @FXML TextField txtInstitucion;

    @FXML ComboBox cmbTipo;

    @FXML TextField txtPaginas;
    @FXML ComboBox cmbConservacion;

    @FXML ComboBox cmbResolucion;
    @FXML TextField txtCantidadImagenes;
    @FXML CheckBox chkColor;

    @FXML TextField txtCantidadLaminas;
    @FXML ComboBox cmbFormato;

    @FXML Label lblMensaje;

    @FXML
    public void initialize(){
        cmbTipo.getItems().addAll("Documento","Fotografia","Plano");
        cmbConservacion.getItems().addAll("Normal","Delicada");
        cmbResolucion.getItems().addAll("300","600","1200");
        cmbFormato.getItems().addAll("A2","A1","A0");
        btnActualizar.setDisable(true);

        txtFecha.setText(String.valueOf(LocalDate.now()));

        txtPaginas.setDisable(true);
        cmbConservacion.setDisable(true);

        cmbResolucion.setDisable(true);
        txtCantidadImagenes.setDisable(true);
        chkColor.setDisable(true);

        txtCantidadLaminas.setDisable(true);
        cmbFormato.setDisable(true);

        cmbTipo.setOnAction((e) -> {
            String tipo= (String) cmbTipo.getValue();
            txtPaginas.setDisable(!"Documento".equals(tipo));
            cmbConservacion.setDisable(!"Documento".equals(tipo));

            cmbResolucion.setDisable(!"Fotografia".equals(tipo));
            txtCantidadImagenes.setDisable(!"Fotografia".equals(tipo));
            chkColor.setDisable(!"Fotografia".equals(tipo));

            txtCantidadLaminas.setDisable(!"Plano".equals(tipo));
            cmbFormato.setDisable(!"Plano".equals(tipo));
        });

        if(estaActualizando()){
            cargarActualizar();
            tituloFormulario.setText("Actualizando codigo: "+TrabajoDigitalizacionRepository.getSeleccionado().getCodigo());
        }

    }

    @FXML
    private void volverTabla() {
        TrabajoDigitalizacionRepository.setSeleccionado(null);
        App.showView("tabla-view.fxml", "Trabajos Registrados");
    }


    @FXML
    private void guardarTrabajoDigitalizacion(){
        int id = 0;
        String estado = "Registrado";

        String codigo = txtCodigo.getText().trim().toUpperCase();
        if (codigo.trim().isEmpty()){
            mostrarError("codigo vacio");
            return;
        }

        if(codigo.length() != 8){
            mostrarError("el codigo debe tener 8 caracteres. ejemplo: ARC-0001");
            return;
        }
        if(!codigo.startsWith("ARC-")) {
            mostrarError("el codigo debe comenzar con ARC-");
            return;
        }
        String numeros = codigo.substring(4);
        int numeroInt;
        try {
            numeroInt = Integer.parseInt(numeros);

        }catch (NumberFormatException e ){
            mostrarError("los ultimos cuatro caracteres del codigo deben ser numeros");
            return;
        }

        String descripcion = txtDescripcion.getText();
        if(descripcion.trim().isEmpty()){
            mostrarError("descripcion vacio");
            return;
        }

        String institucion = txtInstitucion.getText();
        if(institucion.trim().isEmpty()){
            mostrarError("institucion vacio");
            return;
        }

        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText());
        } catch (Exception e) {
            mostrarError("fecha no valida");
            return;
        }
        if (cmbTipo.getValue() == null) {
            mostrarError("seleccione un tipo");
            return;
        }

        if (cmbTipo.getValue().equals("Documento")) {
            String paginasTexto = txtPaginas.getText();
            if(paginasTexto.trim().isEmpty()){
                mostrarError("numero de paginas vacio");
                return;
            }
            int paginas;
            try {
                paginas = Integer.parseInt(txtPaginas.getText());
            } catch (NumberFormatException e) {
                mostrarError("cantidad de paginas debe ser un numero entero");
                return;
            }

            if (cmbConservacion.getValue() == null) {
                mostrarError("seleccione un tipo de conservacion");
                return;
            }
            String conservacion = (String) cmbConservacion.getValue();

            try {
                DocEncuadernado d = new DocEncuadernado(id, codigo, descripcion, fecha, estado, institucion,paginas, conservacion);
                TrabajoDigitalizacionRepository.guardarNuevoTrabajo( d);
            } catch (PersistenciaException e) {
               mostrarError(e.getMessage());
               return;
            }catch (IllegalArgumentException e){
                mostrarError(e.getMessage());
                return;
            }

        } else if (cmbTipo.getValue().equals("Fotografia")) {
            if (cmbResolucion.getValue() == null) {
                mostrarError("seleccione la resolucion");
                return;
            }
            String resolucion = (String) cmbResolucion.getValue();

            String canImagenesTexto = txtCantidadImagenes.getText();
            if(canImagenesTexto.trim().isEmpty()){
                mostrarError("cantidad de imagenes vacio");
                return;
            }
            int canImagenes;
            try {
                canImagenes = Integer.parseInt(canImagenesTexto);
            } catch (NumberFormatException e) {
                mostrarError("la cantidad de imagenes debe ser un numero entero");
                return;
            }

            boolean aColor = chkColor.isSelected();

            try {
                Fotografia f = new Fotografia(id, codigo, descripcion, fecha, estado, institucion,canImagenes, resolucion, aColor);
                TrabajoDigitalizacionRepository.guardarNuevoTrabajo(f);
            } catch (PersistenciaException e) {
                mostrarError(e.getMessage());
                return;
            }catch (IllegalArgumentException e) {
                mostrarError(e.getMessage());
                return;
            }
        }else if (cmbTipo.getValue().equals("Plano")){
            String canLaminasTexto = txtCantidadLaminas.getText();
            if(canLaminasTexto.trim().isEmpty()){
                mostrarError("cantidad de laminas vacio");
                return;
            }
            int canLaminas;
            try {
                canLaminas = Integer.parseInt(txtCantidadLaminas.getText());
            } catch (NumberFormatException e) {
                mostrarError("la cantidad de laminas debe ser un entero");
                return;
            }

            if(cmbFormato.getValue() == null){
                mostrarError("selecione un formato");
                return;
            }
            String formato = String.valueOf(cmbFormato.getValue());

            try {
                Plano p = new Plano(id,codigo,descripcion,fecha,estado,institucion,canLaminas,formato);
                TrabajoDigitalizacionRepository.guardarNuevoTrabajo(p);
            } catch (PersistenciaException e) {
                mostrarError(e.getMessage());
                return;
            }catch (IllegalArgumentException e){
                mostrarError(e.getMessage());
                return;
            }
        }
        volverTabla();
    }

    @FXML
    private void actualizarTrabajoDigitalizacion(){
        TrabajoDigitalizacion seleccionado = TrabajoDigitalizacionRepository.getSeleccionado();
        int id = seleccionado.getId();
        String estado = seleccionado.getEstado();
        String codigo = seleccionado.getCodigo();

        String descripcion = txtDescripcion.getText().trim();
        if(descripcion.trim().isEmpty()){
            mostrarError("descripcion vacio");
            return;
        }

        String institucion = txtInstitucion.getText().trim();
        if(institucion.trim().isEmpty()){
            mostrarError("institucion vacio");
            return;
        }

        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText());
        } catch (Exception e) {
            mostrarError("fecha no valida");
            return;
        }
        if (cmbTipo.getValue() == null) {
            mostrarError("seleccione un tipo");
            return;
        }

        if (cmbTipo.getValue().equals("Documento")) {
            String paginasTexto = txtPaginas.getText();
            if(paginasTexto.trim().isEmpty()){
                mostrarError("numero de paginas vacio");
                return;
            }
            int paginas;
            try {
                paginas = Integer.parseInt(txtPaginas.getText());
            } catch (NumberFormatException e) {
                mostrarError("cantidad de paginas debe ser un numero entero");
                return;
            }

            if (cmbConservacion.getValue() == null) {
                mostrarError("seleccione un tipo de conservacion");
                return;
            }
            String conservacion = (String) cmbConservacion.getValue();

            try {
                DocEncuadernado d = new DocEncuadernado(id, codigo, descripcion, fecha, estado, institucion,paginas, conservacion);
                TrabajoDigitalizacionRepository.actualizarTrabajo( d);
            } catch (PersistenciaException e) {
                mostrarError(e.getMessage());
                return;
            }catch (IllegalArgumentException e){
                mostrarError(e.getMessage());
                return;
            }

        } else if (cmbTipo.getValue().equals("Fotografia")) {
            if (cmbResolucion.getValue() == null) {
                mostrarError("seleccione la resolucion");
                return;
            }
            String resolucion = (String) cmbResolucion.getValue();

            String canImagenesTexto = txtCantidadImagenes.getText();
            if(canImagenesTexto.trim().isEmpty()){
                mostrarError("cantidad de imagenes vacio");
                return;
            }
            int canImagenes;
            try {
                canImagenes = Integer.parseInt(canImagenesTexto);
            } catch (NumberFormatException e) {
                mostrarError("la cantidad de imagenes debe ser un numero entero");
                return;
            }

            boolean aColor = chkColor.isSelected();

            try {
                Fotografia f = new Fotografia(id, codigo, descripcion, fecha, estado, institucion,canImagenes, resolucion, aColor);
                TrabajoDigitalizacionRepository.actualizarTrabajo(f);
            } catch (PersistenciaException e) {
                mostrarError(e.getMessage());
                return;
            }catch (IllegalArgumentException e) {
                mostrarError(e.getMessage());
                return;
            }
        }else if (cmbTipo.getValue().equals("Plano")){
            String canLaminasTexto = txtCantidadLaminas.getText();
            if(canLaminasTexto.trim().isEmpty()){
                mostrarError("cantidad de laminas vacio");
                return;
            }
            int canLaminas;
            try {
                canLaminas = Integer.parseInt(txtCantidadLaminas.getText());
            } catch (NumberFormatException e) {
                mostrarError("la cantidad de laminas debe ser un entero");
                return;
            }

            if(cmbFormato.getValue() == null){
                mostrarError("selecione un formato");
                return;
            }
            String formato = String.valueOf(cmbFormato.getValue());

            try {
                Plano p = new Plano(id,codigo,descripcion,fecha,estado,institucion,canLaminas,formato);
                TrabajoDigitalizacionRepository.actualizarTrabajo(p);
            } catch (PersistenciaException e) {
                mostrarError(e.getMessage());
                return;
            }catch (IllegalArgumentException e){
                mostrarError(e.getMessage());
                return;
            }
        }
        volverTabla();
    }

    @FXML
    private void cargarActualizar(){

        TrabajoDigitalizacion trabajoSeleccionado = TrabajoDigitalizacionRepository.getSeleccionado();
        txtCodigo.setDisable(true);
        btnActualizar.setDisable(false);
        btnGuardar.setDisable(true);

        txtCodigo.setText(trabajoSeleccionado.getCodigo());
        txtFecha.setText(String.valueOf(trabajoSeleccionado.getFecha()));
        txtDescripcion.setText(trabajoSeleccionado.getDescripcion());
        txtInstitucion.setText(trabajoSeleccionado.getNombreInstitucion());
        cmbTipo.setValue(trabajoSeleccionado.getTipo());

        if(trabajoSeleccionado instanceof DocEncuadernado){
            DocEncuadernado doc = (DocEncuadernado) trabajoSeleccionado;
            txtPaginas.setDisable(false);
            cmbConservacion.setDisable(false);
            txtPaginas.setText(String.valueOf(doc.getPaginas()));
            cmbConservacion.setValue(doc.getConservacion());
        }
        else if(trabajoSeleccionado instanceof Fotografia){
            Fotografia foto = (Fotografia) trabajoSeleccionado;
            cmbResolucion.setDisable(false);
            txtCantidadImagenes.setDisable(false);
            chkColor.setDisable(false);

            cmbResolucion.setValue(foto.getResolucion());
            txtCantidadImagenes.setText(String.valueOf(foto.getCanImagenes()));
            chkColor.setSelected(foto.isAColor());
        }
        else if(trabajoSeleccionado instanceof Plano) {
            txtCantidadLaminas.setDisable(false);
            cmbFormato.setDisable(false);
            Plano plano = (Plano) trabajoSeleccionado;
            txtCantidadLaminas.setText(String.valueOf(plano.getCantLaminas()));
            cmbFormato.setValue(plano.getFormato());
        }
        cmbTipo.setDisable(true);

    }

    private void mostrarError( String mensaje ) {
        lblMensaje.setText("Se produjo un error : "+ mensaje);
    }

    private boolean estaActualizando(){
        if(TrabajoDigitalizacionRepository.getSeleccionado() == null){
            return false;
        }
        return true;
    }
}
