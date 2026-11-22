package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class CampaignContainerController implements Initializable {
    @FXML
    private Button btnAdd;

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
    private TableColumn<?, ?> colCampaignsActions;

    @FXML
    private TableColumn<?, ?> colCampaignsCampaign;

    @FXML
    private TableColumn<?, ?> colCampaignsClient;

    @FXML
    private TableColumn<?, ?> colCampaignsEnddate;

    @FXML
    private TableColumn<?, ?> colCampaignsId;

    @FXML
    private TableColumn<?, ?> colCampaignsManager;

    @FXML
    private TableColumn<?, ?> colCampaignsStatus;

    @FXML
    private Label lblRecordCount;

    @FXML
    private TableView<?> tblCampaigns;

    @FXML
    private TextField txtSearch;

    @FXML
    void addOnAction(ActionEvent event) {

    }

    @FXML
    void exportOnAction(ActionEvent event) {

    }

    @FXML
    void filtersOnAction(ActionEvent event) {

    }

    @FXML
    void nextOnAction(ActionEvent event) {

    }

    @FXML
    void previousOnAction(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
