package lk.ijse.nexora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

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
        //scene = new Scene(loadFxml("ManagerDashBoardContainer"));
        //stage.setMaximized(true);



        //Common styles
        scene.getStylesheets().add(
                getClass().getResource("/css/base.css").toExternalForm()
        );

        //Default Light Theme
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());

        //scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        //stage.setTitle("NEXORA SYSTEM");
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.initStyle(StageStyle.UNDECORATED);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}
