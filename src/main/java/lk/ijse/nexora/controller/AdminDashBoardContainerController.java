package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class AdminDashBoardContainerController implements Initializable {
    @FXML
    private Label lblDate;

    @FXML
    private HBox searchContainer;

    @FXML
    private TextField txtGlobalSearch;

    @FXML
    private StackPane AdminDashBoardLoder;

    @FXML
    private Button btnLogOut;

    @FXML
    private Button btnUserAction;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        lblDate.setText(LocalDate.now().format(formatter));

        txtGlobalSearch.focusedProperty().addListener(
                (observable, oldValue, focused) -> {
                    if (focused) {
                        searchContainer.getStyleClass().add("focused-search");
                    } else {
                        searchContainer.getStyleClass().remove("focused-search");
                    }
                }
        );
    }

    @FXML
    void adminLogOutOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LogIn.fxml"));

        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());

        stage.setMaximized(false);   // property eka reset karanawa
        stage.setScene(scene);
        stage.sizeToScene();         // login scene eke size ekata
        stage.centerOnScreen();      // screen eke mediyata
        stage.show();
    }

    @FXML
    void userAccessOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/UserAccountsContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);

//        //Parent root = FXMLLoader.load(getClass().getResource("/view/AddUserForm.fxml"));
//        Parent root = FXMLLoader.load(getClass().getResource("/view/UserAccountsContainer.fxml"));
//
//        // Get existing dashboard container
//        StackPane container = (StackPane) btnUserAction.getScene().lookup("#AdminDashBoardLoder");
//
//        // Replace User Accounts with Add User
//        container.getChildren().setAll(root);
    }

    @FXML
    void clientsContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ClientAccountsContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }
}

