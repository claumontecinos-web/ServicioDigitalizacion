package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
import cl.duoc.serviciodigitalizacion.dao.PersistenciaException;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;
import cl.duoc.serviciodigitalizacion.model.Plano;
import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;
import cl.duoc.serviciodigitalizacion.repository.TrabajoDigitalizacionRepository;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


import java.time.LocalDate;


public class FormController {

    @FXML Label tituloFormulario;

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
        App.showView("tabla-view.fxml", "Lista de servicio");
    }

    @FXML
    private void guardarTrabajoDigitalizacion(){
        TrabajoDigitalizacion digitalizacion;
        try {
            digitalizacion = crearFormulario();
            if(estaActualizando()){
                TrabajoDigitalizacionRepository.actualizarTrabajo(digitalizacion);
            }else
                TrabajoDigitalizacionRepository.guardarNuevoTrabajo(digitalizacion);
            volverTabla();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private TrabajoDigitalizacion crearFormulario() {
        int id = 0;
        String estado = "Registrado";

        if(estaActualizando()){
            id = TrabajoDigitalizacionRepository.getSeleccionado().getId();
            estado = TrabajoDigitalizacionRepository.getSeleccionado().getEstado();
        }

        String codigo = txtCodigo.getText().trim().toUpperCase();
        if (codigo.trim().isEmpty()){
            throw new IllegalArgumentException("codigo vacio");
        }

        if(codigo.length() != 8){
            throw new IllegalArgumentException("el codigo debe tener 8 caracteres. ejemplo: ARC-0001");
        }
        if(!codigo.startsWith("ARC-"))
            throw new IllegalArgumentException("el codigo debe comenzar con ARC-");

        String numeros = codigo.substring(4);
        int numeroInt;
        try {
            numeroInt = Integer.parseInt(numeros);

        }catch (NumberFormatException e ){
            throw new IllegalArgumentException("los ultimos cuatro caracteres del codigo deben ser numeros");
        }


        String descripcion = txtDescripcion.getText();
        if(descripcion.trim().isEmpty()){
            throw new IllegalArgumentException("descripcion vacio");
        }

        String institucion = txtInstitucion.getText();
        if(institucion.trim().isEmpty()){
            throw new IllegalArgumentException("institucion vacio");
        }

        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText());
        } catch (Exception e) {
            throw new IllegalArgumentException("fecha no valida");
        }
        if (cmbTipo.getValue() == null) {
            throw new IllegalArgumentException("seleccione un tipo");
        }

        if (cmbTipo.getValue().equals("Documento")) {
            String paginasTexto = txtPaginas.getText();
            if(paginasTexto.trim().isEmpty()){
                throw new IllegalArgumentException("numero de paginas vacio");
            }
            int paginas;
            try {
                 paginas = Integer.parseInt(txtPaginas.getText());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("cantidad de paginas debe ser un numero entero");
            }

            if (cmbConservacion.getValue() == null) {
                throw new IllegalArgumentException("seleccione un tipo de conservacion");
            }
            String conservacion = (String) cmbConservacion.getValue();
            return new DocEncuadernado(id, codigo, descripcion, fecha, estado, institucion,paginas, conservacion);

        } else if (cmbTipo.getValue().equals("Fotografia")) {
            if (cmbResolucion.getValue() == null) {
                throw new IllegalArgumentException("seleccione la resolucion");
            }
            String resolucion = (String) cmbResolucion.getValue();

            String canImagenesTexto = txtCantidadImagenes.getText();
            if(canImagenesTexto.trim().isEmpty()){
                throw  new IllegalArgumentException("cantidad de imagenes vacio");
            }
            int canImagenes;
            try {
                canImagenes = Integer.parseInt(canImagenesTexto);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("la cantidad de imagenes debe ser un numero entero");
            }

            boolean aColor = chkColor.isSelected();
            return new Fotografia(id, codigo, descripcion, fecha, estado, institucion,canImagenes, resolucion, aColor);

        }else if (cmbTipo.getValue().equals("Plano")){
            String canLaminasTexto = txtCantidadLaminas.getText();
            if(canLaminasTexto.trim().isEmpty()){
                throw new IllegalArgumentException("cantidad de laminas vacio");
            }
            int canLaminas;
            try {
                 canLaminas = Integer.parseInt(txtCantidadLaminas.getText());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("la cantidad de laminas debe ser un entero");
            }

            if(cmbFormato.getValue() == null){
                throw new IllegalArgumentException("selecione un formato");
            }
            String formato = String.valueOf(cmbFormato.getValue());
            return new Plano(id,codigo,descripcion,fecha,estado,institucion,canLaminas,formato);
        }else
            throw new IllegalArgumentException("tipo no valido");
    }

    @FXML
    private void cargarActualizar(){

        TrabajoDigitalizacion trabajoSeleccionado = TrabajoDigitalizacionRepository.getSeleccionado();
        txtCodigo.setDisable(true);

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
