package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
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

import java.sql.SQLException;
import java.time.LocalDate;

public class FromController {

    @FXML TextField txtCodigo;
    @FXML TextField txtDescripcion;
    @FXML TextField txtFecha;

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
        }

    }

    @FXML
    private void volverTabla() {
        TrabajoDigitalizacionRepository.setSeleccionado(null);
        App.showView("tabla-view.fxml", "Lista de servicio");
    }

    /*
    @FXML
    private void guardarTrabajoDigitalizacion() throws SQLException {
        String codigo = txtCodigo.getText();
        String descripcion=txtDescripcion.getText();
        if(descripcion.trim().isEmpty()){
            mostrarError("descripcion vacio");
        }
        String estado = "Registrado";
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(txtFecha.getText());
        } catch (Exception e) {
            mostrarError("fecha no valida");
            return;
        }

        if(cmbTipo.getValue() == null){
            mostrarError("seleccione un tipo");
            return;
        }

        if (cmbTipo.getValue().equals("Documento")) {
            int paginas;
            try{
                 paginas= Integer.parseInt(txtPaginas.getText());
            } catch (NumberFormatException e) {
                mostrarError("el numero de paginas debe ser un numero entero");
                return;
            }
            if(cmbConservacion.getValue() == null){
                mostrarError("seleccione un tipo de conservacion");
                return;
            }
            String conservacion = (String) cmbConservacion.getValue();

            try {
                DocEncuadernado doc = new DocEncuadernado(0, codigo,descripcion,fecha,estado, paginas,conservacion);
                TrabajoDigitalizacionRepository.guardarNuevo(doc);
            } catch ( IllegalArgumentException e) {
                mostrarError(e.getMessage());
            }

        } else if (cmbTipo.getValue().equals("Fotografia")) {
            if(cmbResolucion.getValue() == null){
                mostrarError("seleccione una resolucion");
            return;
            }
            String resolucion = (String) cmbResolucion.getValue();

            int canImagenes;
            try {
                canImagenes = Integer.parseInt(txtCantidadImagenes.getText());
            } catch (NumberFormatException e) {
                mostrarError("la cantidad de imagenes debe ser un entero");
                return;
            }
            boolean aColor = chkColor.isSelected();

            try {
                Fotografia foto = new Fotografia(0,codigo,descripcion,fecha,estado,canImagenes,resolucion,aColor);
                TrabajoDigitalizacionRepository.guardarNuevo(foto);
            }catch (IllegalArgumentException e){
                mostrarError(e.getMessage());
                return;
            }
        }
        volverTabla();

    }*/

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
        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    private TrabajoDigitalizacion crearFormulario() {
        int id = 0;

        String codigo = txtCodigo.getText();
        if (codigo.trim().isEmpty()){
            throw new IllegalArgumentException("codigo vacio");
        }

        if(estaActualizando()){
            id = TrabajoDigitalizacionRepository.getSeleccionado().getId();
            codigo = TrabajoDigitalizacionRepository.getSeleccionado().getCodigo();
        }

        String descripcion = txtDescripcion.getText();
        if(descripcion.trim().isEmpty()){
            throw new IllegalArgumentException("descripcion vacio");
        }
        String estado = "Registrado";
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
            int paginas = Integer.parseInt(txtPaginas.getText());
            if (cmbConservacion.getValue() == null) {
                throw new IllegalArgumentException("seleccione un tipo de conservacion");
            }
            String conservacion = (String) cmbConservacion.getValue();
            return new DocEncuadernado(id, codigo, descripcion, fecha, estado, paginas, conservacion);

        } else if (cmbTipo.getValue().equals("Fotografia")) {
            if (cmbResolucion.getValue() == null) {
                throw new IllegalArgumentException("seleccione la resolucion");
            }
            String resolucion = (String) cmbResolucion.getValue();
            int canImagenes = Integer.parseInt(txtCantidadImagenes.getText());
            boolean aColor = chkColor.isSelected();
            return new Fotografia(id, codigo, descripcion, fecha, estado, canImagenes, resolucion, aColor);

        }else if (cmbTipo.getValue().equals("Plano")){
            int canLaminas = Integer.parseInt(txtCantidadLaminas.getText());
            String formato = String.valueOf(cmbFormato.getValue());
            return new Plano(id,codigo,descripcion,fecha,estado,canLaminas,formato);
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
        cmbTipo.setValue(trabajoSeleccionado.getTipo());
        if(trabajoSeleccionado instanceof DocEncuadernado){
            DocEncuadernado doc = (DocEncuadernado) trabajoSeleccionado;
            txtPaginas.setDisable(false);
            cmbConservacion.setDisable(false);
            txtPaginas.setText(String.valueOf(doc.getPaginas()));
            cmbConservacion.setValue(doc.getConservacion());
        }else if(trabajoSeleccionado instanceof Fotografia){
            Fotografia foto = (Fotografia) trabajoSeleccionado;
            cmbResolucion.setDisable(false);
            txtCantidadImagenes.setDisable(false);
            chkColor.setDisable(false);

            cmbResolucion.setValue(foto.getResolucion());
            txtCantidadImagenes.setText(String.valueOf(foto.getCanImagenes()));
            chkColor.setSelected(foto.isAColor());

        } else if(trabajoSeleccionado instanceof Plano) {
            txtCantidadLaminas.setDisable(false);
            cmbFormato.setDisable(false);
            Plano plano = (Plano) trabajoSeleccionado;
            txtCantidadLaminas.setText(String.valueOf(plano.getCantLaminas()));
            cmbFormato.setValue(plano.getFormato());
        }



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
