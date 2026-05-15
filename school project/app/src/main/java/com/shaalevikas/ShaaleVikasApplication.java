package com.shaalevikas;

import android.app.Application;
import com.google.firebase.FirebaseApp;

public class ShaaleVikasApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize Firebase once for the entire app
        try {
            FirebaseApp.initializeApp(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}