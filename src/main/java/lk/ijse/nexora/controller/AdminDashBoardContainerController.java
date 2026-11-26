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

    @FXML
    private Button btnSettings;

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
    void adminAgencyOverviewOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AdminAgencyOverview.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void userAccessOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/UserAccountsContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void clientsContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ClientAccountsContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void EmployeeContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EmployeeContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void servicesPackagesSubscriptionsContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ServicePackageSubscriptionContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void NotificationContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/NotificationContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void aiAssistantContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AiAssistant.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void auditTrailContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AuditTrail.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void settingsContainerOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SettingsContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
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
    void budgetRoiOnAction(ActionEvent event) {

    }

    @FXML
    void campaignsOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CampaignContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void contentAndApprovalsOnAction(ActionEvent event) {

    }

    @FXML
    void contentCalendarOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ContentCalenderContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void graphicDesignOnAction(ActionEvent event) {

    }

    @FXML
    void invoicePaymentOnAction(ActionEvent event) {

    }

    @FXML
    void kpiAnalyticsOnAction(ActionEvent event) {

    }

    @FXML
    void projectTasksOnAction(ActionEvent event) {

    }

    @FXML
    void quotationsOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/QuotationContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void reportsOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ReportContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }

    @FXML
    void socialMediaOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SocialMediaContainer.fxml"));
        Parent form = loader.load();
        AdminDashBoardLoder.getChildren().setAll(form);
    }
}

