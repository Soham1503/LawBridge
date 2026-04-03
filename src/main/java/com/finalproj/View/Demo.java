package com.finalproj.View;

import javafx.application.Application;
import javafx.stage.Stage;

public class Demo extends Application{

    @Override
    public void start(Stage arg0) throws Exception {
        HomePage hp = new HomePage(arg0);
        hp.showHomePage();
    }
}