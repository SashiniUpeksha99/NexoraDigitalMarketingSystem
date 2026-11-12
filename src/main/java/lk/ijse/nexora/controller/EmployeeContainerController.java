package lk.ijse.nexora.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lk.ijse.nexora.db.DBConnection;
import lk.ijse.nexora.model.tbl.EmployeeTbl;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class EmployeeContainerController implements Initializable {
    public static int startTab = 0;

    @FXML
    private TabPane tabEmployeeModule;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnExport;

    @FXML
    private Button btnFilters;

    @FXML
    private Button btnFingerprintEnrolment;

    @FXML
    private Button btnManualCorrection;

    @FXML
    private Button btnNext;

    @FXML
    private Button btnPrevious;

    @FXML
    private Button btnRecordCheckInOut;

    @FXML
    private ComboBox<?> cmbDateCategory;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private TableColumn<?, ?> colAttendanceActions;

    @FXML
    private TableColumn<?, ?> colAttendanceE;

    @FXML
    private TableColumn<?, ?> colAttendanceH;

    @FXML
    private TableColumn<?, ?> colAttendanceIn;

    @FXML
    private TableColumn<?, ?> colAttendanceOut;

    @FXML
    private TableColumn<?, ?> colAttendanceS;

    @FXML
    private TableColumn<EmployeeTbl, Void> colEmployeesActions;

    @FXML
    private TableColumn<?, ?> colEmployeesDepartment;

    @FXML
    private TableColumn<?, ?> colEmployeesDesignation;

    @FXML
    private TableColumn<?, ?> colEmployeesHired;

    @FXML
    private TableColumn<?, ?> colEmployeesId;

    @FXML
    private TableColumn<?, ?> colEmployeesName;

    @FXML
    private TableColumn<?, ?> colEmployeesStatus;

    @FXML
    private Label lblRecordCount;

    @FXML
    private TableView<?> tblAttendance;

    @FXML
    private TableView<EmployeeTbl> tblEmployees;

    @FXML
    private TextField txtSearch;


    // Leave Request Tab
    @FXML
    private Button btnAddLeaveRequest;

    @FXML
    private Button btnExportLeaveRequest;

    @FXML
    private Button btnFiltersLeaveRequest;

    @FXML
    private Button btnPreviousLeaveRequest;

    @FXML
    private ComboBox<?> cmbStatusLeaveRequest;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsActions;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsDays;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsEmployee;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsId;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsStart;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsStatus;

    @FXML
    private TableColumn<?, ?> colLeaveRequestsType;

    @FXML
    private Label lblRecordCountLeaveRequest;

    @FXML
    private TableView<?> tblLeaveRequests;

    @FXML
    private TextField txtSearchLeaveRequest;



    @Override
    public void initialize(URL location, ResourceBundle resources) {

        tabEmployeeModule.getSelectionModel().select(startTab);
        startTab = 0;

        colEmployeesId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colEmployeesName.setCellValueFactory(new PropertyValueFactory<>("employeeFullName"));
        colEmployeesDepartment.setCellValueFactory(new PropertyValueFactory<>("employeeDepartment"));
        colEmployeesDesignation.setCellValueFactory(new PropertyValueFactory<>("employeeDesignation"));
        colEmployeesHired.setCellValueFactory(new PropertyValueFactory<>("employeeHired"));
        colEmployeesStatus.setCellValueFactory(new PropertyValueFactory<>("employeesStatus"));

        loadEmployeeTable();
        addActionButtons();
    }

    @FXML
    void addEmployeeOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddEmployeeForm.fxml"));
        StackPane container = (StackPane) btnAdd.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    public List<EmployeeTbl> getAllEmployee() {

        List<EmployeeTbl> employeeList = new ArrayList<EmployeeTbl>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String query = "SELECT * FROM employee";

            Statement stmt = conn.createStatement();
            ResultSet result = stmt.executeQuery(query);

            while(result.next()) {
//                int client_id = result.getInt("client_id");
//                int user_id = result.getInt("user_id");
//                String business_name = result.getString("business_name");
//                String  contact_name = result.getString("contact_name");
//                String email = result.getString("email");
//                String phone = result.getString("phone");
//                boolean active = result.getBoolean("active");

                //Client client = new Client(client_id,user_id, business_name,contact_name, email,phone,active);
                EmployeeTbl employee = new EmployeeTbl(1,"saman", "SE", "Senior engineer", Date.valueOf("2026-11-11"),true);
                employeeList.add(employee);
            }
            stmt.close();

        } catch(SQLException e) {
            e.printStackTrace();
            System.out.println("Something went wrong!");
        }
        return employeeList;
    }

    public void loadEmployeeTable(){
        List<EmployeeTbl> clientList = getAllEmployee();
        ObservableList<EmployeeTbl> obList = FXCollections.observableArrayList(clientList);
        tblEmployees.setItems(obList);
    }

    @FXML
    void exportOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("Export / Print");
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void filtersOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FilterRecords.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void fingerprintEnrolmentOnAction(ActionEvent event) {

    }

    @FXML
    void manualCorrectionOnAction(ActionEvent event) {

    }

    @FXML
    void nextOnAction(ActionEvent event) {

    }

    @FXML
    void previousOnAction(ActionEvent event) {

    }

    @FXML
    void recordCheckInOutOnAction(ActionEvent event) {

    }

    private void addActionButtons() {
        colEmployeesActions.setMinWidth(240);
        colEmployeesActions.setPrefWidth(240);

        colEmployeesActions.setCellFactory(column -> new TableCell<EmployeeTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(
                        btnView,
                        btnEdit,
                        btnDelete
                );

                btnView.setOnAction(event -> {
                    EmployeeTbl employeeTbl = getTableView().getItems().get(getIndex());

                    Parent root = null;
                    try {

                        root = FXMLLoader.load(getClass().getResource("/view/EmployeeDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);

                });

                btnEdit.setOnAction(event -> {
                    EmployeeTbl employeeTbl = getTableView().getItems().get(getIndex());

                    Parent root = null;
                    try {

                        root = FXMLLoader.load(getClass().getResource("/view/EditEmployeeForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);

                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteEmployeePopUp.fxml"));
                    Parent root = null;

                    try {
                        root = loader.load();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    Stage stage = new Stage();
                    Scene scene = new Scene(root);

                    scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
                    scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
                    // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

                    stage.setScene(scene);
                    //stage.initStyle(StageStyle.UNDECORATED);
                    stage.initModality(Modality.APPLICATION_MODAL);
                    stage.setResizable(false);
                    stage.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(pane);
                }
            }
        });
    }


    // Leave Request Tab
    @FXML
    void LeaveRequestExportOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void addLeaveRequestOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddLeaveRequestForm.fxml"));
        StackPane container = (StackPane) btnAdd.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void leaveRequestFiltersOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FilterRecords.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());

        stage.setScene(scene);
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    @FXML
    void leaveRequestPreviousOnAction(ActionEvent event) {

    }

    @FXML
    void leaveRequestNextOnAction(ActionEvent event) {

    }

}
