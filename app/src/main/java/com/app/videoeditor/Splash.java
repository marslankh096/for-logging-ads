package com.app.videoeditor;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log; // for logging
import androidx.appcompat.app.AppCompatActivity;

public class Splash extends AppCompatActivity {
    private Ads ads;
    private boolean isNavigated = false; // double navigation rokne ke liye
    private static final String TAG = "SplashActivity"; // log tag

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Log.d(TAG, "onCreate: Splash started");

        ads = new Ads(this);
        ads.loadAd();
        Log.d(TAG, "onCreate: Ad loading started");

        // 3 sec ke baad agar ad show na hua to MainActivity pe chale jao
        new Handler().postDelayed(() -> {
            if (!isNavigated) {
                Log.d(TAG, "Handler 3s: Ad not shown, moving to MainActivity");
                startMainActivity();
            } else {
                Log.d(TAG, "Handler 3s: Already navigated, skipping");
            }
        }, 3000);

        // Ad ko try karo show karne ka
        new Handler().postDelayed(() -> {
            Log.d(TAG, "Handler 1s: Trying to show ad");
            ads.show(new Ads.AdListener() {
                @Override
                public void onDismissed() {
                    Log.d(TAG, "Ad dismissed, navigating to MainActivity");
                    if (!isNavigated) {
                        startMainActivity();
                    }
                }

                @Override
                public void onFailed() {
                    Log.d(TAG, "Ad failed to show, navigating to MainActivity");
                    if (!isNavigated) {
                        startMainActivity();
                    }
                }
            });
        }, 1000); // 1 sec delay diya taki ad load hone ka chance mile
    }

    private void startMainActivity() {
        isNavigated = true;
        Log.d(TAG, "startMainActivity: Navigating to MainActivity");
        startActivity(new Intent(Splash.this, MainActivity.class));
        finish();
    }
}
