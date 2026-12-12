package cl.duoc.serviciodigitalizacion;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application{

    @Override
    public void start(Stage stage) {
        App.setStage(stage);
        App.showView("tabla-view.fxml", "servicios registrados");

    }

    public static void main(String[] args) {launch(args);
    }
}
