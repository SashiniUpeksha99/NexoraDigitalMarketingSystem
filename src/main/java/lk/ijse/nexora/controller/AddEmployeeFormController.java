package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import lk.ijse.nexora.db.DBConnection;
import lk.ijse.nexora.model.Employee;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class AddEmployeeFormController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSave;

    @FXML
    private ComboBox<?> cmbAssignedManager;

    @FXML
    private ComboBox<?> cmbDepartment;

    @FXML
    private ComboBox<?> cmbEmploymentType;

    @FXML
    private ComboBox<?> cmbJobRoleDesignation;

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private ComboBox<?> cmbSystemRole;

    @FXML
    private DatePicker dtpHireDate;

    @FXML
    private TabPane tabForm;

    @FXML
    private TextArea txaAssignedCampaigns;

    @FXML
    private TextArea txaAssignedProjects;

    @FXML
    private TextField txtBasicSalary;

    @FXML
    private TextField txtEmployeePhoto;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtWorkEmail;

    @FXML
    void cancelOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    public  void addEmployee(Employee employee) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO employee (user_id,department_id, name,designation,basic_salary,active) VALUES (?, ?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1 , employee.getUserId());
            pstmt.setInt(2 , employee.getDepartmentId());
            pstmt.setString(3 , employee.getName());
            pstmt.setString(4 , employee.getDesignation());
            pstmt.setBigDecimal(5 , employee.getBasicSalary());
            pstmt.setBoolean(6 , employee.isActive());

            int result = pstmt.executeUpdate();

            if(result>0) {
                new Alert(Alert.AlertType.INFORMATION,"Employee saved successfully!").show();
            } else {
                new Alert(Alert.AlertType.ERROR,"Something went wrong!").show();
            }
            pstmt.close();

        }catch(SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Something went wrong!").show();
        }
    }

    @FXML
    void saveOnAction(ActionEvent event) throws IOException {
//        String business_name = "kusum";
//        String contact_name = "s145";
//        String email = "saman@gmail.com";
//        String phone = "071";
//        boolean active = true;

        addEmployee(new Employee(1,1,1,"Kumara","SE", BigDecimal.valueOf(459999.00),true));

        Parent root = FXMLLoader.load(getClass().getResource("/view/EmployeeContainer.fxml"));
        StackPane container = (StackPane) btnSave.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
