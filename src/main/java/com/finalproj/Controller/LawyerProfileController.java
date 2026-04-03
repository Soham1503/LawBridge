package com.finalproj.Controller;

import com.finalproj.Dao.*;
import com.finalproj.Model.Lawyer;
import com.finalproj.Model.NGO;

import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.util.List;

public class LawyerProfileController {
    private LawyerDao lawyerDao = new LawyerDao();
    public boolean addLawyerInfo(Lawyer lawyer) {
        try{
            lawyerDao.addData("Lawyer", lawyer.getEmail(), lawyer);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public List<Lawyer> getAllLawyers(String Collection) {

        try {
            return lawyerDao.getDataList(Collection);
        }catch(Exception exp) {
            exp.printStackTrace();
        }
        return null;

    }

    public Lawyer getLawyer(String Collection, String email) {

        try {
            return lawyerDao.getData(Collection, email);
        }catch(Exception exp) {
            exp.printStackTrace();
        }
        return null;

    }
}