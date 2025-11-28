package com.example.bmicalculator;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText ageEditText;
    private RadioGroup genderRadioGroup;
    private EditText weightEditText;
    private EditText heightEditText;
    private TextView calculateButton;
    private ImageView imageMale;
    private ImageView imageFemale;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ageEditText = findViewById(R.id.age);
        genderRadioGroup = findViewById(R.id.genderRadioGroup);
        weightEditText = findViewById(R.id.weight);
        heightEditText = findViewById(R.id.height);
        calculateButton = findViewById(R.id.calculate);
        imageMale = findViewById(R.id.imageMale);
        imageFemale = findViewById(R.id.imageFemale);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });
        genderRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.maleRadioButton) {
                    imageMale.setVisibility(View.VISIBLE);
                    imageFemale.setVisibility(View.GONE);
                } else if (checkedId == R.id.femaleRadioButton) {
                    imageMale.setVisibility(View.GONE);
                    imageFemale.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private void calculateBMI() {
        String ageStr = ageEditText.getText().toString();
        String weightStr = weightEditText.getText().toString();
        String heightStr = heightEditText.getText().toString();

        int selectedGenderId = genderRadioGroup.getCheckedRadioButtonId();

        if (selectedGenderId == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show();
            return;
        }

        String gender = selectedGenderId == R.id.maleRadioButton ? "Male" : "Female";

        if (TextUtils.isEmpty(ageStr)) {
            Toast.makeText(this, "Please enter your age", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(weightStr)) {
            Toast.makeText(this, "Please enter your weight", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(heightStr)) {
            Toast.makeText(this, "Please enter your height", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);
        float weight = Float.parseFloat(weightStr);
        float heightCm = Float.parseFloat(heightStr);
        float heightM = heightCm / 100;

        if (heightM <= 0) {
            Toast.makeText(this, "Height must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }
        if (age <= 0) {
            Toast.makeText(this, "Age must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        } else if (age >=100) {
            Toast.makeText(this, "Age must be Smaller than 100", Toast.LENGTH_SHORT).show();
            return;
        }
        if (weight <= 0) {
            Toast.makeText(this, "Weigth must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }

        float bmi = weight / (heightM * heightM);

        String bmiCategory = categorizeBMI(bmi, age, gender);

        String bmiResult = String.format("%.2f", bmi);
        String bmiResults = bmiCategory;

        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("BMI_RESULT", bmiResult);
        intent.putExtra("BMI_RESULTS", bmiResults);
        intent.putExtra("GENDER", gender);
        intent.putExtra("AGE", ageStr);
        intent.putExtra("WEIGHT", weightStr);
        intent.putExtra("HEIGHT", heightStr);
        startActivity(intent);
    }

    private String categorizeBMI(float bmi, int age, String gender) {
        String category;

        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            category = "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            category = "Overweight";
        } else {
            category = "Obesity";
        }
        return category;
    }
}