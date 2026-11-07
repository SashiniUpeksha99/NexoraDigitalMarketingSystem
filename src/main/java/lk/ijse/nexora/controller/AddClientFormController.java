package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import lk.ijse.nexora.db.DBConnection;
import lk.ijse.nexora.model.Client;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class AddClientFormController implements Initializable {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSave;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    @FXML
    void addNewClientCancelOnAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/view/ClientAccountsContainer.fxml"));
        StackPane container = (StackPane) btnCancel.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    @FXML
    void saveNewClientOnAction(ActionEvent event) throws IOException {

//        String userFullName = txtUserFullName.getText().trim();
//        String temPassword = txtTemPassword.getText().trim();
//        UserRole role = UserRole.ADMIN;
//        String email = txtUserEmail.getText().trim();
//        String phone = "071";
//        Boolean active = accountStatus.getValue();

        String business_name = "kusum";
        String contact_name = "s145";
        String email = "saman@gmail.com";
        String phone = "071";
        boolean active = true;

        addClient(new Client(100,1,business_name,contact_name,email,phone,active));

        Parent root = FXMLLoader.load(getClass().getResource("/view/ClientAccountsContainer.fxml"));
        StackPane container = (StackPane) btnSave.getScene().lookup("#AdminDashBoardLoder");
        container.getChildren().setAll(root);
    }

    public  void addClient(Client client) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();

            String query = "INSERT INTO client (user_id,business_name, contact_name,email,phone,active) VALUES (?, ?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1 , client.getUserId());
            pstmt.setString(2 , client.getBusinessName());
            pstmt.setString(3 , client.getContactName());
            pstmt.setString(4 , client.getEmail());
            pstmt.setString(5 , client.getPhone());
            pstmt.setBoolean(6 , client.isActive());

            int result = pstmt.executeUpdate();

            if(result>0) {
                new Alert(Alert.AlertType.INFORMATION,"Client saved successfully!").show();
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
