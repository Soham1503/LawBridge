// package com.finalproj.Controller;

// //import com.finalproj.view;
// import javafx.stage.Stage;
// import com.finalproj.view.UserDashboard;
// import com.finalproj.view.LawyerDashboard;
// import com.finalproj.view.NGODashboard;
// import javafx.scene.control.Alert;
// import javafx.scene.control.Alert.AlertType;

// public class LoginController {

//     public void handleLogin(String username, String password, Stage stage) {
//         if (username.equalsIgnoreCase("user")) {
//             new UserDashboard(stage).creatScene();
//         } else if (username.equalsIgnoreCase("lawyer")) {
//             new LawyerDashboard(stage).CreateScene();
//         } else if (username.equalsIgnoreCase("ngo")) {
//             new NGODashboard(stage).createScene();
//         } else {
//             Alert alert = new Alert(AlertType.ERROR);
//             alert.setTitle("Login Failed");
//             alert.setHeaderText("Invalid Credentials");
//             alert.setContentText("Please enter correct username and password.");
//             alert.showAndWait();
//         }
//     }
// }