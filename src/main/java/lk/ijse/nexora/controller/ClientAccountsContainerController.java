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

public class ClientAccountsContainerController implements Initializable {

    @FXML
    private Button btnAddClient;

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
    private TableColumn<?, ?> colCampaignCount;

    @FXML
    private TableColumn<?, ?> colCompany;

    @FXML
    private TableColumn<?, ?> colContact;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colIndustry;

    @FXML
    private TableColumn<?, ?> colManager;

    @FXML
    private TableColumn<?, ?> colPhone;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private Label lblRecordCount;

    @FXML
    private TableView<?> tblClientAccounts;

    @FXML
    private TextField txtSearch;

    @FXML
    private BorderPane userAccountsContainer;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    void addClientOnAction(ActionEvent event) throws IOException {
        //Parent root = FXMLLoader.load(getClass().getResource("/view/AddClientForm.fxml"));
        Parent root = FXMLLoader.load(getClass().getResource("/view/ClientDetailsOverview.fxml"));

        StackPane container = (StackPane) btnAddClient.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }
}
