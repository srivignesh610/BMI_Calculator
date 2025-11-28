package com.example.bmicalculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView resultTextView,resultText,genderTextView,ageTextView,weightTextView,heightTextView;
    ImageView back;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resultTextView = findViewById(R.id.resultTextView);
        resultText = findViewById(R.id.resultText);
        genderTextView = findViewById(R.id.genderTextView);
        ageTextView = findViewById(R.id.ageTextView);
        weightTextView = findViewById(R.id.weightTextView);
        heightTextView = findViewById(R.id.heightTextView);
        back = findViewById(R.id.back);

        back.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            startActivity(intent);
        });

        Intent intent = getIntent();
        String bmiResult = intent.getStringExtra("BMI_RESULT");
        String bmiResults = intent.getStringExtra("BMI_RESULTS");
        String gender = intent.getStringExtra("GENDER");
        String age = intent.getStringExtra("AGE");
        String weight = intent.getStringExtra("WEIGHT");
        String height = intent.getStringExtra("HEIGHT");

        resultTextView.setText(bmiResult);
        resultText.setText(bmiResults);
        genderTextView.setText(gender);
        ageTextView.setText(age);
        weightTextView.setText(weight);
        heightTextView.setText(height);

    }
}
