package com.example.runneranimation;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    // משתנים גלובליים - זמינים לכל המתודות
    private Handler handler;
    Button btnStart, btnStop;
    private Runnable runAnimation;
    private ImageView runner;
    private float x = 0;  // מיקום אופקי
    private int screenWidth;  // רוחב המסך
    private float speed = 5;  // מהירות התנועה
    boolean movingRight = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnStart=findViewById(R.id.btnStart);
        btnStop=findViewById(R.id.btnStop);

        // חיבור לאייקון מה-XML
        runner = findViewById(R.id.runner);

        // יצירת Handler
        handler = new Handler();

        runAnimation = new Runnable() {
            @Override
            public void run() {

                if (movingRight) {
                    x = x + speed;
                    speed = speed + 0.05f;  // תוספת מהירות קטנה בכל פריים
                    if (x > screenWidth) {
                        movingRight = false;
                        runner.setScaleX(-1);  // הפוך שמאלה
                    }
                }else {
                    x = x - speed;
                    speed = speed + 0.05f;  // תוספת מהירות קטנה בכל פריים
                    if (x < -100) {
                        movingRight = true;
                        runner.setScaleX(1);  // הפוך ימינה
                    }
                }


                runner.setX(x);
                handler.postDelayed(runAnimation, 30);
            }
        };
        // קבל את רוחב המסך
        screenWidth = getResources().getDisplayMetrics().widthPixels;
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                x=0;
                // יצירת המשימה שתרוץ שוב ושוב

                // התחל את האנימציה
                handler.post(runAnimation);
                btnStart.setEnabled(false);
                btnStop.setEnabled(true);
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeCallbacks(runAnimation);
                btnStart.setEnabled(true);
                btnStop.setEnabled(false);
            }
        });
        }

}