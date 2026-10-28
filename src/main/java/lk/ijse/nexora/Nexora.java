package lk.ijse.nexora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Nexora extends Application{

    private static Scene scene;

    public static Parent loadFxml(String fxml) throws IOException {
        FXMLLoader fXMLLoader = new FXMLLoader(Nexora.class.getResource("/view/"+fxml+".fxml"));
        return fXMLLoader.load();
    }

    @Override
    public void start(Stage stage) throws Exception {
        scene = new Scene(loadFxml("LogIn"), 1000, 600);
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}
