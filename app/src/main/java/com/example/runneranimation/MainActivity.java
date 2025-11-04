package com.example.runneranimation;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Handler;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    // משתנים גלובליים - זמינים לכל המתודות
    private Handler handler;

    private Runnable runAnimation;
    private ImageView runner;
    private float x = 0;  // מיקום אופקי
    private int screenWidth;  // רוחב המסך
    private float speed = 5;  // מהירות התנועה

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // חיבור לאייקון מה-XML
        runner = findViewById(R.id.runner);

        // יצירת Handler
        handler = new Handler();

        // קבל את רוחב המסך
        screenWidth = getResources().getDisplayMetrics().widthPixels;

        // יצירת המשימה שתרוץ שוב ושוב
        runAnimation = new Runnable() {
            @Override
            public void run() {
                    x = x + speed;
                 speed = speed + 0.05f;  // תוספת מהירות קטנה בכל פריים

                    if (x > screenWidth) {
                      x = -100;
                     speed = 5;  // איפוס מהירות בחזרה להתחלה
                  }


                // אם הרץ הגיע לקצה - חזור להתחלה
                    if (x > screenWidth) {
                        x = -100;  // התחל מחוץ למסך משמאל
                    }

                    runner.setX(x);
                    handler.postDelayed(this, 30);
            }
        };
        // התחל את האנימציה
        handler.post(runAnimation);
    }

}