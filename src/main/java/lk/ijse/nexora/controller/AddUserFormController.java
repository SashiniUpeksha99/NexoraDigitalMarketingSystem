package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import lk.ijse.nexora.db.DBConnection;
import lk.ijse.nexora.enums.UserRole;
import lk.ijse.nexora.model.User;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class AddUserFormController  implements Initializable {
    @FXML
    private DatePicker accExpiryDate;

    @FXML
    private ComboBox<Boolean> accountStatus;

    @FXML
    private Label lblRecordCount;

    @FXML
    private ComboBox<?> linkedMember;

    @FXML
    private ComboBox<?> permissionPresent;

    @FXML
    private ComboBox<?> requirePasswordChange;

    @FXML
    private ComboBox<UserRole> role=null;

    @FXML
    private TextField txtTemPassword;

    @FXML
    private TextField txtUserEmail;

    @FXML
    private TextField txtUserFullName;

    @FXML
    private TextField txtUsername;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnCancel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    void saveNewUserOnAction(ActionEvent event) throws IOException {
//        String userFullName = txtUserFullName.getText().trim();
//        String temPassword = txtTemPassword.getText().trim();
//        UserRole role = UserRole.ADMIN;
//        String email = txtUserEmail.getText().trim();
//        String phone = "071";
//        Boolean active = accountStatus.getValue();

        String userFullName = "kusum";
        String temPassword = "s145";
        UserRole role = UserRole.ADMIN;
        String email = "saman@gmail.com";
        String phone = "071";
        boolean active = true;

        addUser(new User(100,userFullName,temPassword,role,email,phone,active));

        Parent root = FXMLLoader.load(getClass().getResource("/view/UserAccountsContainer.fxml"));
        StackPane container = (StackPane) btnSave.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);

    }

    @FXML
    void cancelNewUserOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/UserAccountsContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    public  void addUser(User user) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO user (username, password_hash, role,email,phone,active) VALUES (?, ?, ?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1 , user.getUsername());
            pstmt.setString(2 , user.getPassword());
            pstmt.setString(3 , String.valueOf(user.getRole()));
            pstmt.setString(4 , user.getEmail());
            pstmt.setString(5 , user.getPhone());
            pstmt.setBoolean(6 , user.isActive());

            int result = pstmt.executeUpdate();

            if(result>0) {
                new Alert(Alert.AlertType.INFORMATION,"User saved successfully!").show();
            } else {
                new Alert(Alert.AlertType.ERROR,"Something went wrong!").show();
            }
            pstmt.close();

        }catch(SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Something went wrong!").show();
        }
    }

}
