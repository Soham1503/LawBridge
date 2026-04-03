package com.finalproj.Dao;


import java.util.*;
import java.util.concurrent.CompletableFuture;

import com.finalproj.Model.User;
import com.google.api.core.ApiFuture;
import com.google.api.services.storage.Storage.BucketAccessControls.List;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;

public class UserDao {
    
    public static Firestore userdb;

    public void addData(String collection, String Document, User user) {
        //System.out.println("user " + user + "collection" +collection+"Doc"+Document);
        DocumentReference docref = userdb.collection(collection).document(Document);
        ApiFuture<WriteResult> result = docref.set(user);
        try{
            result.get();
        }catch(Exception e) {
            e.printStackTrace();
        }
    }
    public java.util.List<User> getDataList(String doctrack_collection) throws InterruptedException {
        try {
            CollectionReference doctrack_colRef = userdb.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            java.util.List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            java.util.List<User> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                User model = doctrack_document.toObject(User.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public CompletableFuture<User> getSingleUser(String collection,String documentId){
        CompletableFuture<User> future = new CompletableFuture<>();
        new Thread(() -> {
            try{
                DocumentReference docRef = userdb.collection(collection).document(documentId);

                ApiFuture<DocumentSnapshot> apiFuture = docRef.get();
                DocumentSnapshot document = apiFuture.get();

                if(document.exists()){
                    future.complete(document.toObject(User.class));
                }else{
                    future.complete(null);
                }
            }catch(Exception e){
                future.completeExceptionally(e);
            }
        }).start();

        return future;

        // try{
        //     DocumentReference docRef = userdb.collection(collection).document(documentId);

        //     ApiFuture<DocumentSnapshot> future = docRef.get();

        //     DocumentSnapshot document = future.get();

        //     if(document.exists()){
        //         User user = document.toObject(User.class);
        //         return user;
        //     }else{
        //         System.out.println("No such document");
        //         return null;
        //     }
        // }catch(Exception e){
        //     e.printStackTrace();
        // }
        //return null;
    }

}