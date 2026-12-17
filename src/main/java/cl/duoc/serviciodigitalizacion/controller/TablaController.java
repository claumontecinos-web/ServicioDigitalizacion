package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
import cl.duoc.serviciodigitalizacion.dao.PersistenciaException;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;
import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;
import cl.duoc.serviciodigitalizacion.repository.TrabajoDigitalizacionRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class TablaController {


    @FXML private TableView<TrabajoDigitalizacion> tblTrabajosDigitalizacion;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colCodigo;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colTipo;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colInstitucion;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colEstado;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colValor;

    @FXML private Label lblEstado;

    private final ObservableList<TrabajoDigitalizacion> listaObsTrabajos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));


        tblTrabajosDigitalizacion.setItems(listaObsTrabajos);
        cargarTrabajos();
    }

    @FXML
    private void eliminarTrabajo(){
        TrabajoDigitalizacion seleccionado = tblTrabajosDigitalizacion.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un trabajo");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        TrabajoDigitalizacionRepository.eliminar(seleccionado);
        cargarTrabajos();
    }

    public void cargarTrabajos()  {
        try {

            listaObsTrabajos.setAll(TrabajoDigitalizacionRepository.getTrabajosDigitalizacion());
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void abrirFormulario() {
        TrabajoDigitalizacionRepository.setSeleccionado(null);
        App.showView("form-view.fxml", "Registrar Trabajo");
    }

    @FXML
    private void actualizarTrabajo(){
        TrabajoDigitalizacion seleccionado = tblTrabajosDigitalizacion.getSelectionModel().getSelectedItem();
        if(seleccionado == null){
            mostrarError("seleccione un trabajo a actualizar");
            return;
        }
        TrabajoDigitalizacionRepository.setSeleccionado(seleccionado);

        App.showView("form-view.fxml", "Actualizando ");
    }

    @FXML
    private void cambiarEstado(){
        TrabajoDigitalizacion seleccionado = tblTrabajosDigitalizacion.getSelectionModel().getSelectedItem();

        if(seleccionado == null){
            mostrarError("seleccione un trabajo de digitalizacion");
            return;
        }

        if(seleccionado.getEstado().equalsIgnoreCase("Registrado")){
            seleccionado.setEstado("En proceso");
        }else if (seleccionado.getEstado().equalsIgnoreCase("En proceso")) {
            seleccionado.setEstado("Listo");
        }else if (seleccionado.getEstado().equalsIgnoreCase("Listo")){
            seleccionado.setEstado("Cerrado");
        }else if(seleccionado.getEstado().equalsIgnoreCase("Cerrado")){
            mostrarError("Servicio ya cerrado");
        }
        try {
            TrabajoDigitalizacionRepository.actualizarTrabajo(seleccionado);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        cargarTrabajos();
    }


    private void mostrarError( String mensaje ) {
        lblEstado.setText("Se produjo un error : "+ mensaje);
    }
}

