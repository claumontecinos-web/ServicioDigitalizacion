package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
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
        LocalDate fecha= LocalDate.parse(txtFecha.getText());
        String estado = "Registrado";


        if (cmbTipo.getValue().equals("Documento")) {
            int paginas= Integer.parseInt(txtPaginas.getText());
            String conservacion = (String) cmbConservacion.getValue();
            DocEncuadernado doc = new DocEncuadernado(0, codigo,descripcion,fecha,estado, paginas,conservacion);
            DigitalizacionRepository.guardarNuevo(doc);

        } else if (cmbTipo.getValue().equals("Fotografia")) {
            String resolucion = (String) cmbResolucion.getValue();
            int canImagenes = Integer.parseInt(txtCantidadImagenes.getText());
            boolean aColor = false;

            Fotografia foto = new Fotografia(0,codigo,descripcion,fecha,estado,canImagenes,resolucion,aColor);
            if (chkColor.isSelected())
                foto.activarColor();

            try {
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
