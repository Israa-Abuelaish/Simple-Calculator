package com.example.simplecalc;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.simplecalc.databinding.ActivityMainBinding;
import com.example.simplecalc.databinding.ActivityResultBinding;

public class ResultActivity extends AppCompatActivity {

    public static ActivityResultBinding resultBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        resultBinding=ActivityResultBinding.inflate(getLayoutInflater());
        setContentView(resultBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.finalResult), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        if (getIntent() != null) {
            String num1 = getIntent().getStringExtra("FIRST_NUMBER");
            String num2 = getIntent().getStringExtra("SECOND_NUMBER");
            String result = getIntent().getStringExtra("FINAL_RESULT");
            String operation = getIntent().getStringExtra("OPERATION_TYPE");

            String displaySummary = "Operation Summary \n\n" +
                    "• First Number: " + num1 + "\n" +
                    "• Second Number: " + num2 + "\n" +
                    "• Operation Used: " + operation + "\n\n" +
                    " Final Calculated Result: " + result;


            resultBinding.result.setText(displaySummary);
        }

    }
}