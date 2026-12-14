package co.edu.univalle.poe.mvc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MemoriaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MemoriaApplication.class.getResource("view/memoria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 790, 630);
        stage.setTitle("Bloques de memoria");
        stage.setScene(scene);
        stage.show();
    }
}
