package com.finalproj.Controller;

import java.util.List;
import java.util.concurrent.CompletableFuture;

// import com.finalproj.Dao.UserDao;
// import com.finalproj.Dao.UserDao;
// import com.finalproj.Model.User;
// import javafx.scene.control.Alert;
// import javafx.scene.control.TextField;

// import java.sql.Connection;

// public class UserFormController {
//     private UserDao userDAO = new UserDao();

//     public void submitUserForm(TextField fullName, TextField email, TextField phone, TextField address) {
//         try {
//            // User user = new User(0, fullName.getText(), email.getText(), phone.getText(), address.getText());
//            User user = new User(0, fullName.getText(), email.getText(), phone.getText(), null);
//             userDAO.addData("User",fullName.getText() + "_User",user);
//             showSuccess("Report submitted successfully.");
//         } catch (Exception e) {
//             showError("Error submitting report: " + e.getMessage());
//         }
//     }

//     private void showSuccess(String message) {
//         Alert alert = new Alert(Alert.AlertType.INFORMATION);
//         alert.setTitle("Success");
//         alert.setHeaderText("Submission Successful");
//         alert.setContentText(message);
//         alert.showAndWait();
//     }

//     private void showError(String message) {
//         Alert alert = new Alert(Alert.AlertType.ERROR);
//         alert.setTitle("Error");
//         alert.setHeaderText("Submission Failed");
//         alert.setContentText(message);
//         alert.showAndWait();
//     }
// }

import com.finalproj.Dao.NGODAO;
import com.finalproj.Dao.UserDao;
import com.finalproj.Model.NGO;
import com.finalproj.Model.User;

public class UserFormController{
    private UserDao userdao = new UserDao();
    public boolean addUser(User user) {
        try{
            System.out.println("user model " + user);
            userdao.addData("user", user.getFullName(), user);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public List<User> getAllUserInfo(String Collection) {

        try {

            return userdao.getDataList(Collection);
        }catch(Exception e) {

            e.printStackTrace();

        }
        return null;
    }

    public CompletableFuture<User> getSingleUser(String collection, String documentId){
        try{
            return userdao.getSingleUser(collection, documentId);
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}