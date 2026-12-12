
package cl.duoc.serviciodigitalizacion;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App  {
    private static Stage mainStage;

    public App() {
    }

    public static void setStage(Stage stage) {
        mainStage = stage;
    }

    public static void showView(String fxml, String title) {
        URL resource = App.class.getResource("/cl/duoc/serviciodigitalizacion/view/" + fxml);
        try {
            Parent root = new FXMLLoader(resource).load();
            Scene scene = new Scene(root);
            mainStage.setTitle(title);
            mainStage.setScene(scene);
            mainStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
