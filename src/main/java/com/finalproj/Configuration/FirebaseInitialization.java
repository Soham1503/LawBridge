package com.finalproj.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import com.finalproj.Dao.LawyerDao;
import com.finalproj.Dao.NGODAO;
import com.finalproj.Dao.UserDao;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

/**
 * Class for initializing Firebase configuration.
 */
public class FirebaseInitialization {

        // static {
        //         try {
        //                 initializeFirebase();
        //         } catch (Exception e) {
        //                 System.err.println("❌ Firebase Initialization failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        //                 e.printStackTrace(); // shows exact root cause of ExceptionInInitializerError
        //         }
        // }

        public static void initializeFirebase() throws IOException {
        // Load from resources using class loader
        // FileInputStream serviceAccount = new FileInputStream("src/main/resources/ngo.json");
        InputStream serviceAccount = FirebaseInitialization.class
                .getClassLoader()
                .getResourceAsStream("ngo.json");

        if (serviceAccount == null) {
                throw new FileNotFoundException("Could not find ngo.json in resources.");
        }

        FirebaseOptions options = new FirebaseOptions.Builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

                System.out.println(FirebaseApp.getApps().isEmpty());
        // Prevent multiple initializations
        if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
        }

        Firestore db = FirestoreClient.getFirestore();
        // System.out.println(db);
        NGODAO.ngoDb = db;
        UserDao.userdb = db;
        LawyerDao.lawyerDb = db;
        }
}
