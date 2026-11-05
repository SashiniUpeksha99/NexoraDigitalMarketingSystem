package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class UserAccountsContainerController implements Initializable {

    @FXML
    private Button btnAddUser;

    @FXML
    private Button btnExport;

    @FXML
    private Button btnFilters;

    @FXML
    private Button btnNext;

    @FXML
    private Button btnPrevious;

    @FXML
    private ComboBox<?> cmbDateCategory;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private TableColumn<?, ?> colActions;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colLastActive;

    @FXML
    private TableColumn<?, ?> colRole;

    @FXML
    private TableColumn<?, ?> colStaffPreset;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colUser;

    @FXML
    private Label lblRecordCount;

    @FXML
    private TableView<?> tblUserAccounts;

    @FXML
    private TextField txtSearch;

    @FXML
    private BorderPane userAccountsContainer;

    @Override
    public void initialize (URL location, ResourceBundle resources) {

    }
    @FXML
    void addUserOnAction(ActionEvent event) throws IOException {
        //Parent root = FXMLLoader.load(getClass().getResource("/view/AddUserForm.fxml"));
        Parent root = FXMLLoader.load(getClass().getResource("/view/UserDetailsOverview.fxml"));

        // Get existing dashboard container
        StackPane container = (StackPane) btnAddUser.getScene().lookup("#AdminDashBoardLoder");

        // Replace User Accounts with Add User
        container.getChildren().setAll(root);
    }
}
