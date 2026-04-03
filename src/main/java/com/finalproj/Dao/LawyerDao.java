package com.finalproj.Dao;

import com.finalproj.Model.Lawyer;
import com.finalproj.Model.NGO;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;

import java.sql.*;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

public class LawyerDao {
    public static Firestore lawyerDb;
    public LawyerDao(){}

    

    public void addData(String collection, String document, Lawyer lawyer) throws InterruptedException, ExecutionException{
        System.out.println( "Collection"+ collection + "Document"+ document+ "Lawyer"+ lawyer );
        DocumentReference docRef = lawyerDb.collection(collection).document(document);
        ApiFuture<WriteResult> result = docRef.set(lawyer);
        result.get();

    }
    //private Connection conn;

    // public LawyerDao(Connection conn) {
    //     this.conn = conn;
    // }

    // public void insertLawyer(Lawyer lawyer) throws SQLException {
    //     String sql = "INSERT INTO lawyers (name, specialization, cases_solved, success_rate, experience) VALUES (?, ?, ?, ?, ?)";
    //     PreparedStatement stmt = conn.prepareStatement(sql);
    //     stmt.setString(1, lawyer.getName());
    //     stmt.setString(2, lawyer.getSpecialization());
    //     stmt.setInt(3, lawyer.getCasesSolved());
    //     stmt.setInt(5, lawyer.getExperience());
    //     stmt.executeUpdate();
    // }

    // Add updateLawyer, getLawyerById, etc., as needed
public java.util.List<Lawyer> getDataList(String doctrack_collection) throws ExecutionException, InterruptedException {
        try {
            CollectionReference doctrack_colRef = lawyerDb.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            java.util.List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            java.util.List<Lawyer> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                Lawyer model = doctrack_document.toObject(Lawyer.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public Lawyer getData(String collection, String email) throws InterruptedException, ExecutionException{

        if (email == null || email.trim().isEmpty()) {
        throw new IllegalArgumentException("Email/document ID is null or empty.");
    }

    DocumentSnapshot docRef = lawyerDb.collection(collection).document(email).get().get();
    Lawyer lawyer = docRef.toObject(Lawyer.class);
    return lawyer;
    }
}