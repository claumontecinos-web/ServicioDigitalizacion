package cl.duoc.serviciodigitalizacion;


import cl.duoc.serviciodigitalizacion.repository.TrabajoDigitalizacionRepository;
import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application{

    @Override
    public void start(Stage stage) {
        TrabajoDigitalizacionRepository.cargarDigitalizaciones();
        App.setStage(stage);
        App.showView("tabla-view.fxml", "Trabajos registrados");
    }

    public static void main(String[] args) {launch(args);
    }
}
