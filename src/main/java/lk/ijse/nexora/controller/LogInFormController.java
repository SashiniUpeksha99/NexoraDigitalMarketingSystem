package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LogInFormController implements Initializable {
    @FXML
    private VBox logInForm;

    @Override
    public void initialize(URL url, ResourceBundle rb){
    }

    @FXML
    void forgotPasswordOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ResetForm.fxml"));
        Parent form = loader.load();
        logInForm.getChildren().setAll(form);
    }

    @FXML
    void logInOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DashBoardContainer.fxml"));

        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);

        //Common styles
        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        //Default Light Theme
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        //scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setMaximized(false);   // safe side ekata
        stage.setScene(scene);
        stage.show();
        stage.setMaximized(true);
    }
}
