module infof307 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires javafx.media;
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
    requires annotations;
    requires java.desktop;
    exports view;
    opens view to javafx.fxml;
    exports controller;
    opens controller to javafx.fxml;
    exports model;
    exports view.programView;
    opens view.programView to javafx.fxml;
    exports view.exerciseView;
    opens view.exerciseView to javafx.fxml;
    exports model.database;
    exports view.sessionView;
    opens view.sessionView to javafx.fxml;
    exports view.statisticsView;
    opens view.statisticsView to javafx.fxml;
    opens model to javafx.fxml;
    exports view.errorMessages;
    opens view.errorMessages to javafx.fxml;
    exports view.musicView;
    opens view.musicView to javafx.fxml;


}