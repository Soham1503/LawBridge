package com.finalproj;

import java.io.IOException;

import com.finalproj.Configuration.FirebaseInitialization;
import com.finalproj.View.Demo;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {

        try {
            FirebaseInitialization.initializeFirebase();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        System.out.println("Hello world!");
        Application.launch(Demo.class,args);
    }
}