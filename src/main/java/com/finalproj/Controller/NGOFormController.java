package com.finalproj.Controller;

import com.finalproj.Dao.NGODAO;
import com.finalproj.Model.Lawyer;
import com.finalproj.Model.NGO;

import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class NGOFormController{
    private NGODAO ngodao = new NGODAO();
    public boolean addNGO(NGO ngo) {
        try{
            ngodao.addData("NGO", ngo.getName(), ngo);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public List<NGO> getAllNgos(String Collection) {

        try {
            return ngodao.getDataList(Collection);
        }catch(Exception exp) {
            exp.printStackTrace();
        }
        return null;
    }
}



// public class NGOFormController {
//     private NGODAO ngoDAO =new NGODAO();
//     public void handleFormSubmit(NGO nn){
//         try{
//             ngoDAO.saveUser(nn);

//         }catch(Exception e){
            
//         }
//     }



    // public NGOFormController(Connection connection) {
    //     this.ngoDAO = new NGODAO(connection);
    // }

    // public void registerNGO() {
    //     try {
    //         NGO nn = new NGO(0, null, null, null, null, null, null, null);
    //         ngoDAO.insertNGO(nn);
    //     //     showSuccess("NGO registered successfully.");
    //     // } catch (Exception e) {
    //     //     showError("Error registering NGO: " + e.getMessage());
    //     // }
    // }



    // private void showSuccess(String message) {
    //     Alert alert = new Alert(Alert.AlertType.INFORMATION);
    //     alert.setTitle("Success");
    //     alert.setHeaderText("Registration Successful");
    //     alert.setContentText(message);
    //     alert.showAndWait();
    // }

    // private void showError(String message) {
    //     Alert alert = new Alert(Alert.AlertType.ERROR);
    //     alert.setTitle("Error");
    //     alert.setHeaderText("Registration Failed");
    //     alert.setContentText(message);
    //     alert.showAndWait();
    // }
//}
