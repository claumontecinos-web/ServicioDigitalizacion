package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;
import cl.duoc.serviciodigitalizacion.model.TrabajoDigitalizacion;
import cl.duoc.serviciodigitalizacion.repository.DigitalizacionRepository;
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
    @FXML
    private TableView<TrabajoDigitalizacion> tblDigitalizacion;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colCodigo;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colTipo;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colInstitucion;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colEstado;
    @FXML private TableColumn<TrabajoDigitalizacion, String> colValor;

    @FXML private Label lblEstado;

    private final ObservableList<TrabajoDigitalizacion> listaObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(cellData -> {
                    TrabajoDigitalizacion di = cellData.getValue();
                    String tipo="";
                    if (di instanceof DocEncuadernado) {
                        tipo = "Documento encuadernado";
                    } else if (di instanceof Fotografia) {
                        tipo = "Fotografia";
                    }
                    return new SimpleStringProperty(tipo);
                });
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valorTotal"));

        tblDigitalizacion.setItems(listaObs);
        cargarTrabajos();
    }

    @FXML
    private void eliminarTrabajo(){
        TrabajoDigitalizacion seleccionado = tblDigitalizacion.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un servicio");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        DigitalizacionRepository.eliminar(seleccionado);
        cargarTrabajos();
    }

    public void cargarTrabajos()  {
        try {
            listaObs.setAll(DigitalizacionRepository.getTrabajosDigitalizacion());
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void abrirFormulario() {
        App.showView("form-view.fxml", "Registrar Servicio");
    }

    @FXML
    private void cambiarEstado(){
        TrabajoDigitalizacion seleccionado = tblDigitalizacion.getSelectionModel().getSelectedItem();

        if(seleccionado == null){
            mostrarError("seleccione un servicio");
            return;
        }

        if(seleccionado.getEstado().equals("Registrado")){
            seleccionado.setEstado("En proceso");
        }else if (seleccionado.getEstado().equals("En proceso")) {
            seleccionado.setEstado("Listo");
        }else if (seleccionado.getEstado().equals("Listo")){
            seleccionado.setEstado("Cerrado");
        }else if(seleccionado.getEstado().equals("Cerrado")){
            mostrarError("Servicio ya cerrado");
        }
        try {
            DigitalizacionRepository.actualizarDigitalizacion(seleccionado);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        cargarTrabajos();
    }


    private void mostrarError( String mensaje ) {
        lblEstado.setText("Se produjo un error : "+ mensaje);
    }
}

