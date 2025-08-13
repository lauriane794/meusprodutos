package com.example.meusprodutos;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity {
    private static final int SPLASH_DISPLAY_LENGHT = 3000;

@Override
 protected void onCreate(Bundle saveInstanceState){
     super.onCreate(saveInstanceState);
     setContentView(R.layout.activity_splash_screen);

     new Handler().postDelayed(new Runnable() {

         @Override
         public void run() {
             Intent mainintent = new Intent(SplashScreenActivity.this, MainActivity.class);
             startActivity(mainintent);
             finish();

         }
     },SPLASH_DISPLAY_LENGHT);




 }
}
