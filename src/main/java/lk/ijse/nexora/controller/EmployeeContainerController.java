//package lk.ijse.nexora.controller;
//
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
//import javafx.fxml.Initializable;
//import javafx.geometry.Pos;
//import javafx.scene.Parent;
//import javafx.scene.Scene;
//import javafx.scene.control.*;
//import javafx.scene.control.cell.PropertyValueFactory;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.StackPane;
//import javafx.stage.Modality;
//import javafx.stage.Stage;
//import lk.ijse.nexora.db.DBConnection;
//import lk.ijse.nexora.model.tbl.EmployeeTbl;
//
//import java.io.IOException;
//import java.net.URL;
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.ResourceBundle;
//
//public class EmployeeContainerController implements Initializable {
//    public static int startTab = 0;
//
//    @FXML
//    private TabPane tabEmployeeModule;
//
//    @FXML
//    private Button btnAdd;
//
//    @FXML
//    private Button btnExport;
//
//    @FXML
//    private Button btnFilters;
//
//    @FXML
//    private Button btnFingerprintEnrolment;
//
//    @FXML
//    private Button btnManualCorrection;
//
//    @FXML
//    private Button btnNext;
//
//    @FXML
//    private Button btnPrevious;
//
//    @FXML
//    private Button btnRecordCheckInOut;
//
//    @FXML
//    private ComboBox<?> cmbDateCategory;
//
//    @FXML
//    private ComboBox<?> cmbStatus;
//
//    @FXML
//    private TableColumn<?, ?> colAttendanceActions;
//
//    @FXML
//    private TableColumn<?, ?> colAttendanceE;
//
//    @FXML
//    private TableColumn<?, ?> colAttendanceH;
//
//    @FXML
//    private TableColumn<?, ?> colAttendanceIn;
//
//    @FXML
//    private TableColumn<?, ?> colAttendanceOut;
//
//    @FXML
//    private TableColumn<?, ?> colAttendanceS;
//
//    @FXML
//    private TableColumn<EmployeeTbl, Void> colEmployeesActions;
//
//    @FXML
//    private TableColumn<?, ?> colEmployeesDepartment;
//
//    @FXML
//    private TableColumn<?, ?> colEmployeesDesignation;
//
//    @FXML
//    private TableColumn<?, ?> colEmployeesHired;
//
//    @FXML
//    private TableColumn<?, ?> colEmployeesId;
//
//    @FXML
//    private TableColumn<?, ?> colEmployeesName;
//
//    @FXML
//    private TableColumn<?, ?> colEmployeesStatus;
//
//    @FXML
//    private Label lblRecordCount;
//
//    @FXML
//    private TableView<?> tblAttendance;
//
//    @FXML
//    private TableView<EmployeeTbl> tblEmployees;
//
//    @FXML
//    private TextField txtSearch;
//
//
//    // Leave Request Tab
//    @FXML
//    private Button btnAddLeaveRequest;
//
//    @FXML
//    private Button btnExportLeaveRequest;
//
//    @FXML
//    private Button btnFiltersLeaveRequest;
//
//    @FXML
//    private Button btnPreviousLeaveRequest;
//
//    @FXML
//    private ComboBox<?> cmbStatusLeaveRequest;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsActions;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsDays;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsEmployee;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsId;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsStart;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsStatus;
//
//    @FXML
//    private TableColumn<?, ?> colLeaveRequestsType;
//
//    @FXML
//    private Label lblRecordCountLeaveRequest;
//
//    @FXML
//    private TableView<?> tblLeaveRequests;
//
//    @FXML
//    private TextField txtSearchLeaveRequest;
//
//
//
//    @Override
//    public void initialize(URL location, ResourceBundle resources) {
//
//        tabEmployeeModule.getSelectionModel().select(startTab);
//        startTab = 0;
//
//        colEmployeesId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
//        colEmployeesName.setCellValueFactory(new PropertyValueFactory<>("employeeFullName"));
//        colEmployeesDepartment.setCellValueFactory(new PropertyValueFactory<>("employeeDepartment"));
//        colEmployeesDesignation.setCellValueFactory(new PropertyValueFactory<>("employeeDesignation"));
//        colEmployeesHired.setCellValueFactory(new PropertyValueFactory<>("employeeHired"));
//        colEmployeesStatus.setCellValueFactory(new PropertyValueFactory<>("employeesStatus"));
//
//        loadEmployeeTable();
//        addActionButtons();
//    }
//
//    @FXML
//    void addEmployeeOnAction(ActionEvent event) throws IOException {
//        Parent root = FXMLLoader.load(getClass().getResource("/view/AddEmployeeForm.fxml"));
//        StackPane container = (StackPane) btnAdd.getScene().lookup("#AdminDashBoardLoder");
//        container.getChildren().setAll(root);
//    }
//
//    public List<EmployeeTbl> getAllEmployee() {
//
//        List<EmployeeTbl> employeeList = new ArrayList<EmployeeTbl>();
//        try {
//            Connection conn = DBConnection.getInstance().getConnection();
//            String query = "SELECT * FROM employee";
//
//            Statement stmt = conn.createStatement();
//            ResultSet result = stmt.executeQuery(query);
//
//            while(result.next()) {
////                int client_id = result.getInt("client_id");
////                int user_id = result.getInt("user_id");
////                String business_name = result.getString("business_name");
////                String  contact_name = result.getString("contact_name");
////                String email = result.getString("email");
////                String phone = result.getString("phone");
////                boolean active = result.getBoolean("active");
//
//                //Client client = new Client(client_id,user_id, business_name,contact_name, email,phone,active);
//                EmployeeTbl employee = new EmployeeTbl(1,"saman", "SE", "Senior engineer", Date.valueOf("2026-11-11"),true);
//                employeeList.add(employee);
//            }
//            stmt.close();
//
//        } catch(SQLException e) {
//            e.printStackTrace();
//            System.out.println("Something went wrong!");
//        }
//        return employeeList;
//    }
//
//    public void loadEmployeeTable(){
//        List<EmployeeTbl> clientList = getAllEmployee();
//        ObservableList<EmployeeTbl> obList = FXCollections.observableArrayList(clientList);
//        tblEmployees.setItems(obList);
//    }
//
//    @FXML
//    void exportOnAction(ActionEvent event) throws IOException {
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
//        Parent root = loader.load();
//        Stage stage = new Stage();
//        Scene scene = new Scene(root);
//
//        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
//        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());
//
//        stage.setScene(scene);
//        stage.setTitle("Export / Print");
//        //stage.initStyle(StageStyle.UNDECORATED);
//        stage.initModality(Modality.APPLICATION_MODAL);
//        stage.setResizable(false);
//        stage.showAndWait();
//    }
//
//    @FXML
//    void filtersOnAction(ActionEvent event) throws IOException {
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FilterRecords.fxml"));
//        Parent root = loader.load();
//        Stage stage = new Stage();
//        Scene scene = new Scene(root);
//
//        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
//        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());
//
//        stage.setScene(scene);
//        //stage.initStyle(StageStyle.UNDECORATED);
//        stage.initModality(Modality.APPLICATION_MODAL);
//        stage.setResizable(false);
//        stage.showAndWait();
//    }
//
//    @FXML
//    void fingerprintEnrolmentOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void manualCorrectionOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void nextOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void previousOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void recordCheckInOutOnAction(ActionEvent event) {
//
//    }
//
//    private void addActionButtons() {
//        colEmployeesActions.setMinWidth(240);
//        colEmployeesActions.setPrefWidth(240);
//
//        colEmployeesActions.setCellFactory(column -> new TableCell<EmployeeTbl, Void>() {
//
//            private final Button btnView = new Button("View");
//            private final Button btnEdit = new Button("Edit");
//            private final Button btnDelete = new Button("Delete");
//
//            private final HBox pane = new HBox(5);
//
//            {
//                pane.setAlignment(Pos.CENTER);
//                pane.getChildren().addAll(
//                        btnView,
//                        btnEdit,
//                        btnDelete
//                );
//
//                btnView.setOnAction(event -> {
//                    EmployeeTbl employeeTbl = getTableView().getItems().get(getIndex());
//
//                    Parent root = null;
//                    try {
//
//                        root = FXMLLoader.load(getClass().getResource("/view/EmployeeDetailsOverview.fxml"));
//
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
//                    container.getChildren().setAll(root);
//
//                });
//
//                btnEdit.setOnAction(event -> {
//                    EmployeeTbl employeeTbl = getTableView().getItems().get(getIndex());
//
//                    Parent root = null;
//                    try {
//
//                        root = FXMLLoader.load(getClass().getResource("/view/EditEmployeeForm.fxml"));
//
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
//                    container.getChildren().setAll(root);
//
//                });
//
//                btnDelete.setOnAction(event -> {
//                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteEmployeePopUp.fxml"));
//                    Parent root = null;
//
//                    try {
//                        root = loader.load();
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                    Stage stage = new Stage();
//                    Scene scene = new Scene(root);
//
//                    scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//                    scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
//                    // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());
//
//                    stage.setScene(scene);
//                    //stage.initStyle(StageStyle.UNDECORATED);
//                    stage.initModality(Modality.APPLICATION_MODAL);
//                    stage.setResizable(false);
//                    stage.showAndWait();
//                });
//            }
//
//            @Override
//            protected void updateItem(Void item, boolean empty) {
//                super.updateItem(item, empty);
//
//                if (empty) {
//                    setGraphic(null);
//                } else {
//                    setGraphic(pane);
//                }
//            }
//        });
//    }
//
//
//    // Leave Request Tab
//    @FXML
//    void LeaveRequestExportOnAction(ActionEvent event) throws IOException {
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ExportPrint.fxml"));
//        Parent root = loader.load();
//        Stage stage = new Stage();
//        Scene scene = new Scene(root);
//
//        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
//        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());
//
//        stage.setScene(scene);
//        //stage.initStyle(StageStyle.UNDECORATED);
//        stage.initModality(Modality.APPLICATION_MODAL);
//        stage.setResizable(false);
//        stage.showAndWait();
//    }
//
//    @FXML
//    void addLeaveRequestOnAction(ActionEvent event) throws IOException {
//        Parent root = FXMLLoader.load(getClass().getResource("/view/AddLeaveRequestForm.fxml"));
//        StackPane container = (StackPane) btnAdd.getScene().lookup("#AdminDashBoardLoder");
//        container.getChildren().setAll(root);
//    }
//
//    @FXML
//    void leaveRequestFiltersOnAction(ActionEvent event) throws IOException {
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FilterRecords.fxml"));
//        Parent root = loader.load();
//        Stage stage = new Stage();
//        Scene scene = new Scene(root);
//
//        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());
//        // scene.getStylesheets().add(getClass().getResource("/css/darkTheme.css").toExternalForm());
//
//        stage.setScene(scene);
//        //stage.initStyle(StageStyle.UNDECORATED);
//        stage.initModality(Modality.APPLICATION_MODAL);
//        stage.setResizable(false);
//        stage.showAndWait();
//    }
//
//    @FXML
//    void leaveRequestPreviousOnAction(ActionEvent event) {
//
//    }
//
//    @FXML
//    void leaveRequestNextOnAction(ActionEvent event) {
//
//    }
//
//}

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
import lk.ijse.nexora.model.tbl.AttendanceTbl;
import lk.ijse.nexora.model.tbl.EmployeeTbl;
import lk.ijse.nexora.model.tbl.LeaveRequestTbl;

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


    // Attendance Tab
    @FXML
    private Button btnFingerprintEnrolment;

    @FXML
    private Button btnRecordCheckInOut;


    @FXML
    private TableColumn<AttendanceTbl,Void> colAttendanceActions;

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
    private TableView<AttendanceTbl> tblAttendance;


    //
    @FXML
    private Button btnNext;

    @FXML
    private Button btnPrevious;


    @FXML
    private ComboBox<?> cmbDateCategory;

    @FXML
    private ComboBox<?> cmbStatus;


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
    private TableView<EmployeeTbl> tblEmployees;

    @FXML
    private TextField txtSearch;

    // Fingerprint Tab
    @FXML
    private Button btnUseManualAttendance;

    @FXML
    private Button btnStartEnrolment;

    @FXML
    private ComboBox<?> cmbEmployeeNameFingerPrint;

    @FXML
    private ComboBox<?> cmbFinger;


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
    private TableColumn<LeaveRequestTbl, Void> colLeaveRequestsActions;

    @FXML
    private TableColumn<LeaveRequestTbl, Integer> colLeaveRequestsDays;

    @FXML
    private TableColumn<LeaveRequestTbl, String> colLeaveRequestsEmployee;

    @FXML
    private TableColumn<LeaveRequestTbl, String> colLeaveRequestsId;

    @FXML
    private TableColumn<LeaveRequestTbl, String> colLeaveRequestsStart;

    @FXML
    private TableColumn<LeaveRequestTbl, String> colLeaveRequestsStatus;

    @FXML
    private TableColumn<LeaveRequestTbl, String> colLeaveRequestsType;

    @FXML
    private Label lblRecordCountLeaveRequest;

    @FXML
    private TableView<LeaveRequestTbl> tblLeaveRequests;

    @FXML
    private TextField txtSearchLeaveRequest;



    @Override
    public void initialize(URL location, ResourceBundle resources) {

        tabEmployeeModule.getSelectionModel().select(startTab);
        startTab = 0;

        // Employee details table
        colEmployeesId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colEmployeesName.setCellValueFactory(new PropertyValueFactory<>("employeeFullName"));
        colEmployeesDepartment.setCellValueFactory(new PropertyValueFactory<>("employeeDepartment"));
        colEmployeesDesignation.setCellValueFactory(new PropertyValueFactory<>("employeeDesignation"));
        colEmployeesHired.setCellValueFactory(new PropertyValueFactory<>("employeeHired"));
        colEmployeesStatus.setCellValueFactory(new PropertyValueFactory<>("employeesStatus"));

        loadEmployeeTable();
        addActionButtons();

        // Leave Request table
        colLeaveRequestsId.setCellValueFactory(new PropertyValueFactory<>("leaveId"));
        colLeaveRequestsEmployee.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colLeaveRequestsType.setCellValueFactory(new PropertyValueFactory<>("leaveType"));
        colLeaveRequestsDays.setCellValueFactory(new PropertyValueFactory<>("days"));
        colLeaveRequestsStart.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        colLeaveRequestsStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        addLeaveRequestActionButtons();
        loadLeaveRequestTable();

        // Check-In/ Check-Out table
        colAttendanceE.setCellValueFactory(new PropertyValueFactory<>("employeeName"));
        colAttendanceIn.setCellValueFactory(new PropertyValueFactory<>("checkIn"));
        colAttendanceOut.setCellValueFactory(new PropertyValueFactory<>("checkOut"));
        colAttendanceH.setCellValueFactory(new PropertyValueFactory<>("workingHours"));
        colAttendanceS.setCellValueFactory(new PropertyValueFactory<>("status"));

        addEnrollmentActionButtons();
        loadAttendanceTable();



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

    // Attendance Tab
    @FXML
    void addFingerPrintEnrolmentOnAction(ActionEvent event) {
        // tab pane eke tab athara yanna
        tabEmployeeModule.getSelectionModel().select(3);
    }

    @FXML
    void recordCheckInOutOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/AddEmployeeAttendance.fxml"));
        StackPane container = (StackPane) btnAdd.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    // ------------lode attendance enrolle record to table -----------------

    private ObservableList<AttendanceTbl> attendanceList = FXCollections.observableArrayList();

    private void loadAttendanceTable() {

        attendanceList.clear();

        attendanceList.add(new AttendanceTbl(1, 101, "Kasun Perera", "08:15", "17:00", "08:45", "Present"));
        tblAttendance.setItems(attendanceList);
    }

    private void addEnrollmentActionButtons() {
        colAttendanceActions.setMinWidth(240);
        colAttendanceActions.setPrefWidth(240);

        colAttendanceActions.setCellFactory(column -> new TableCell<AttendanceTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    AttendanceTbl attendanceTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/AttendanceRecordOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    AttendanceTbl attendanceTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/AttendanceManualEdit.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteAttendanceRecord.fxml"));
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

                    stage.setScene(scene);
                    stage.initModality(Modality.APPLICATION_MODAL);
                    stage.setResizable(false);
                    stage.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    // Fingerprint Tab
    @FXML
    void startFingerPrintEnrolmentOnAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FingerPrintUnavailable.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        Scene scene = new Scene(root);

//        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
//        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());

//        stage.setScene(scene);
//        stage.initModality(Modality.APPLICATION_MODAL);
//        stage.setResizable(false);
//        stage.showAndWait();

        //Stage stage = new Stage();
        stage.initOwner(btnFingerprintEnrolment.getScene().getWindow());   // <- aluthen damma

        scene.getStylesheets().add(getClass().getResource("/css/base.css").toExternalForm());
        scene.getStylesheets().add(getClass().getResource("/css/lightTheme.css").toExternalForm());

        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        stage.showAndWait();
    }

    @FXML
    void useManualAttendanceOnAction(ActionEvent event) throws IOException {
        // tab pane eke tab athara yanna
        tabEmployeeModule.getSelectionModel().select(2);
    }

    //
    @FXML
    void nextOnAction(ActionEvent event) {

    }

    @FXML
    void previousOnAction(ActionEvent event) {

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

    // leave request table data lode
    public List<LeaveRequestTbl> getAllLeaveRequests() {
        List<LeaveRequestTbl> list = new ArrayList<>();

        // Sample data until the leave_request table is ready.
        list.add(new LeaveRequestTbl("LEV-024", "Nethmi Jayawardena", "Annual leave", 2, "05 Oct 2026", "Submitted"));
        list.add(new LeaveRequestTbl("LEV-025", "Kavindu Fernando", "Medical leave", 1, "28 Sep 2026", "Approved"));
        list.add(new LeaveRequestTbl("LEV-026", "Dilshan Perera", "Casual leave", 1, "02 Oct 2026", "Rejected"));

        // Database version - use it when the table exists (change the column names to yours):
        // try {
        //     Connection conn = DBConnection.getInstance().getConnection();
        //     Statement stmt = conn.createStatement();
        //     ResultSet result = stmt.executeQuery("SELECT * FROM leave_request");
        //     while (result.next()) {
        //         list.add(new LeaveRequestTbl(
        //                 result.getString("leave_id"),
        //                 result.getString("employee_name"),
        //                 result.getString("leave_type"),
        //                 result.getInt("days"),
        //                 result.getString("start_date"),
        //                 result.getString("status")));
        //     }
        //     stmt.close();
        // } catch (SQLException e) {
        //     e.printStackTrace();
        // }
        return list;
    }

    public void loadLeaveRequestTable() {
        ObservableList<LeaveRequestTbl> obList = FXCollections.observableArrayList(getAllLeaveRequests());
        tblLeaveRequests.setItems(obList);
        lblRecordCountLeaveRequest.setText(obList.size() + " records | Page 1 of 1");
    }

//    private void openPage(Button source, String fxml) {
//        try {
//            Parent root = FXMLLoader.load(getClass().getResource("/view/" + fxml + ".fxml"));
//            StackPane container = (StackPane) source.getScene().lookup("#AdminDashBoardLoder");
//            container.getChildren().setAll(root);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    private void addLeaveRequestActionButtons() {
        colLeaveRequestsActions.setMinWidth(240);
        colLeaveRequestsActions.setPrefWidth(240);

        colLeaveRequestsActions.setCellFactory(column -> new TableCell<LeaveRequestTbl, Void>() {

            private final Button btnView = new Button("View");
            private final Button btnEdit = new Button("Edit");
            private final Button btnDelete = new Button("Delete");

            private final HBox pane = new HBox(5);

            {
                pane.setAlignment(Pos.CENTER);
                pane.getChildren().addAll(btnView, btnEdit, btnDelete);

                btnView.setOnAction(event -> {
                    LeaveRequestTbl leaveRequestTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/LeaveRequestDetailsOverview.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnView.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnEdit.setOnAction(event -> {
                    LeaveRequestTbl leaveRequestTbl = getTableView().getItems().get(getIndex());
                    Parent root = null;

                    try {
                        root = FXMLLoader.load(getClass().getResource("/view/EditLeaveRequestForm.fxml"));

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    StackPane container = (StackPane) btnEdit.getScene().lookup("#AdminDashBoardLoder");
                    container.getChildren().setAll(root);
                });

                btnDelete.setOnAction(event -> {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DeleteLeaveRequest.fxml"));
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

                    stage.setScene(scene);
                    stage.initModality(Modality.APPLICATION_MODAL);
                    stage.setResizable(false);
                    stage.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }


}
