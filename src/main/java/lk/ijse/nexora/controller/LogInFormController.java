package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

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
}
