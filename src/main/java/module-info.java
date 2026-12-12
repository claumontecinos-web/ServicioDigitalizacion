module cl.duoc.serviciodigitalizacion {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.serviciodigitalizacion to javafx.fxml;
    opens cl.duoc.serviciodigitalizacion.controller to javafx.fxml;
    opens cl.duoc.serviciodigitalizacion.model to javafx.fxml;


    exports cl.duoc.serviciodigitalizacion;
    exports cl.duoc.serviciodigitalizacion.controller;
    exports cl.duoc.serviciodigitalizacion.model;
}