package com.khit.test.myapplication;

import android.os.Bundle;
import android.view.View;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etDate;
    private TextView tvCurrentWeight, tvHighestWeight, tvLowestWeight, tvAverageWeight, tvMotivation;
    private FakeChartView chartView;

    // 20+ real motivational messages
    private final String[] motivationalMessages = {
            "Stay consistent and you'll see results!",
            "Every step counts toward your goal!",
            "Great job! Keep up the momentum!",
            "Believe in yourself and your journey.",
            "Small changes make a big difference.",
            "Progress, not perfection!",
            "You're stronger than you think.",
            "Keep pushing—your future self will thank you!",
            "Success is the sum of small efforts, repeated.",
            "Don’t give up. Great things take time.",
            "Discipline is the bridge between goals and accomplishment.",
            "Your body can stand almost anything. It’s your mind you have to convince.",
            "Strive for progress, not perfection.",
            "You don’t have to be extreme, just consistent.",
            "Push yourself, because no one else is going to do it for you.",
            "Every accomplishment starts with the decision to try.",
            "Slow progress is better than no progress.",
            "Dream big, work hard, stay focused.",
            "It does not matter how slowly you go as long as you do not stop.",
            "You are capable of amazing things.",
            "Be stronger than your excuses.",
            "Little by little, a little becomes a lot.",
            "If you’re tired of starting over, stop giving up.",
            "Your only limit is your mind.",
            "Sweat is just fat crying.",
            "Results happen over time, not overnight.",
            "Motivation gets you started. Habit keeps you going.",
            "You didn’t come this far to only come this far.",
            "The pain you feel today will be the strength you feel tomorrow.",
            "One day or day one. You decide."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etDate = findViewById(R.id.etDate);
        tvCurrentWeight = findViewById(R.id.tvCurrentWeight);
        tvHighestWeight = findViewById(R.id.tvHighestWeight);
        tvLowestWeight = findViewById(R.id.tvLowestWeight);
        tvAverageWeight = findViewById(R.id.tvAverageWeight);
        tvMotivation = findViewById(R.id.tvMotivation);
        chartView = findViewById(R.id.graph);

        AppCompatButton btnLogWeight = findViewById(R.id.btnLogWeight);
        AppCompatButton btnAbout = findViewById(R.id.btnAbout);

        btnLogWeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chartView.randomize(); // New chart each time
                int idx = new Random().nextInt(motivationalMessages.length);
                tvMotivation.setText(motivationalMessages[idx]);
            }
        });

        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
            }
        });
    }
}