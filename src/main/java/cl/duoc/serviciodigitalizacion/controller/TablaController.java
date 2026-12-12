package cl.duoc.serviciodigitalizacion.controller;

import cl.duoc.serviciodigitalizacion.App;
import cl.duoc.serviciodigitalizacion.model.DocEncuadernado;
import cl.duoc.serviciodigitalizacion.model.Fotografia;
import cl.duoc.serviciodigitalizacion.model.Digitalizacion;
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

public class TablaController {
    @FXML
    private TableView<Digitalizacion> tblDigitalizacion;
    @FXML private TableColumn<Digitalizacion, String> colCodigo;
    @FXML private TableColumn<Digitalizacion, String> colTipo;
    @FXML private TableColumn<Digitalizacion, String> colInstitucion;
    @FXML private TableColumn<Digitalizacion, String> colEstado;
    @FXML private TableColumn<Digitalizacion, String> colValor;

    @FXML private Label lblEstado;

    private final ObservableList<Digitalizacion> listaObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(cellData -> {
                    Digitalizacion di = cellData.getValue();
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
        cargarDatos();
    }

    @FXML
    private void eliminarDigitalizacion(){
        Digitalizacion seleccionado = tblDigitalizacion.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un servicio");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        DigitalizacionRepository.eliminar(seleccionado);
        cargarDatos();
    }

    public void cargarDatos()  {
        try {
            listaObs.setAll(DigitalizacionRepository.getDigitalizaciones());
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }

    }

    @FXML
    private void abrirFormulario() {
        App.showView("form-view.fxml", "Registrar Servicio");
    }



    private void mostrarError( String mensaje ) {
        lblEstado.setText("Se produjo un error : "+ mensaje);
    }
}

