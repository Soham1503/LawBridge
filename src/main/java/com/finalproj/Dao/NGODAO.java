package com.finalproj.Dao;

import com.finalproj.Model.NGO;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class NGODAO {

    public static Firestore ngoDb;

    public NGODAO() {
        // Always initialize Firestore in constructor
        this.ngoDb = FirestoreClient.getFirestore();
    }

    // ✅ Add NGO data to a collection with a document ID
    public void addData(String collection, String documentId, NGO ngo) throws InterruptedException, ExecutionException {
        if (documentId == null || documentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Document ID must not be null or empty.");
        }
        DocumentReference docRef = ngoDb.collection(collection).document(documentId);
        ApiFuture<WriteResult> result = docRef.set(ngo);
        result.get(); // wait for completion
    }

    // ✅ Get a single NGO document
    public NGO getData(String collection, String documentId) throws ExecutionException, InterruptedException {
        if (documentId == null || documentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Document ID must not be null or empty.");
        }

        DocumentReference docRef = ngoDb.collection(collection).document(documentId);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        DocumentSnapshot document = future.get();

        if (document.exists()) {
            return document.toObject(NGO.class);
        } else {
            System.out.println("No NGO found with ID: " + documentId);
            return null;
        }
    }

    // ✅ Get list of all NGOs in a collection
    public List<NGO> getDataList(String collection) throws ExecutionException, InterruptedException {
        CollectionReference collectionRef = ngoDb.collection(collection);
        ApiFuture<QuerySnapshot> future = collectionRef.get();
        QuerySnapshot snapshot = future.get();

        List<NGO> ngoList = new ArrayList<>();
        for (QueryDocumentSnapshot doc : snapshot.getDocuments()) {
            NGO ngo = doc.toObject(NGO.class);
            ngoList.add(ngo);
            //System.out.println("Soham--------- " + ngoList);
        }

        return ngoList;
    }

    // ✅ Alias to getData (optional)
    // public static NGO getNGOData(String collection, String documentId) throws ExecutionException, InterruptedException {
    //     if (documentId == null || documentId.trim().isEmpty()) {
    //         throw new IllegalArgumentException("Document ID must not be null or empty.");
    //     }

    //     Firestore db = FirestoreClient.getFirestore();
    //     DocumentReference docRef = db.collection(collection).document(documentId);
    //     ApiFuture<DocumentSnapshot> future = docRef.get();
    //     DocumentSnapshot document = future.get();

    //     if (document.exists()) {
    //         return document.toObject(NGO.class);
    //     } else {
    //         System.out.println("No NGO found with ID: " + documentId);
    //         return null;
    //     }
    // }
}
