package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
import cl.duoc.serviciodigitalizacion.model.Digitalizacion;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;
import cl.duoc.serviciodigitalizacion.repository.DigitalizacionRepository;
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

    @FXML Label lblMensaje;

    @FXML
    public void initialize(){
        cmbTipo.getItems().addAll("Documento","Fotografia");
        cmbConservacion.getItems().addAll("Normal","Delicada");
        cmbResolucion.getItems().addAll("300","600","1200");
    }

    @FXML
    private void volverTabla() {
        App.showView("tabla-view.fxml", "Lista de servicio");
    }

    @FXML
    private void guardarDigitalizacion() throws SQLException {

        String codigo=txtCodigo.getText();
        String descripcion=txtDescripcion.getText();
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
                DigitalizacionRepository.guardarNuevo(doc);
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
                DigitalizacionRepository.guardarNuevo(foto);
            }catch (IllegalArgumentException e){
                mostrarError(e.getMessage());
                return;
            }
        }
        volverTabla();

    }

    private void mostrarError( String mensaje ) {
        lblMensaje.setText("Se produjo un error : "+ mensaje);
    }
}
