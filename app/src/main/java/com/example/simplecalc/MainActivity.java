package com.example.simplecalc;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.simplecalc.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private double finalResult = 0.0;
    private int currentTextColor = Color.BLACK;
    private String operationType = "";
    private String val1Str = "", val2Str = "";

    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.finalResult), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState != null) {
            finalResult = savedInstanceState.getDouble("RESULT_KEY");
            currentTextColor = savedInstanceState.getInt("COLOR_KEY");
            operationType = savedInstanceState.getString("OP_KEY");
            val1Str = savedInstanceState.getString("VAL1_KEY");
            val2Str = savedInstanceState.getString("VAL2_KEY");

            mainBinding.result.setText(String.valueOf(finalResult));
            mainBinding.result.setTextColor(currentTextColor);
        }
        mainBinding.buttonAdd.setOnClickListener(v -> calculate('+', Color.BLUE));
        mainBinding.buttonSub.setOnClickListener(v -> calculate('-', Color.RED));
        mainBinding.buttonMul.setOnClickListener(v -> calculate('*', Color.GREEN));
        mainBinding.buttonDiv.setOnClickListener(v -> calculate('/', Color.DKGRAY));

        mainBinding.result.setOnClickListener(v -> {
            if (operationType.isEmpty()) {
                Toast.makeText(MainActivity.this, "Calculate the number : ", Toast.LENGTH_SHORT).show();
                return;
            }


            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("FIRST_NUMBER", val1Str);
            intent.putExtra("SECOND_NUMBER", val2Str);
            intent.putExtra("FINAL_RESULT", String.valueOf(finalResult));
            intent.putExtra("OPERATION_TYPE", operationType);
            startActivity(intent);
        });
    }

    private void calculate(char op, int color) {
        val1Str = mainBinding.number1.getText().toString().trim();
        val2Str = mainBinding.number2.getText().toString().trim();


        if (val1Str.isEmpty() || val2Str.isEmpty()) {
            Toast.makeText(this, "Enter the two number: ", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(val1Str);
        double num2 = Double.parseDouble(val2Str);

        switch (op) {
            case '+': finalResult = num1 + num2; operationType = "Addition (+)"; break;
            case '-': finalResult = num1 - num2; operationType = "Subtraction (-)"; break;
            case '*': finalResult = num1 * num2; operationType = "Multiplication (*)"; break;
            case '/':
                if (num2 == 0) {
                    Toast.makeText(this, "It cannot be divided by zero!", Toast.LENGTH_SHORT).show();
                    return;
                }
                finalResult = num1 / num2;
                operationType = "Division (/)";
                break;
        }

        mainBinding.result.setText(String.valueOf(finalResult));
        currentTextColor = color;
        mainBinding.result.setTextColor(currentTextColor);
    }



    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putDouble("RESULT_KEY", finalResult);
        outState.putInt("COLOR_KEY", currentTextColor);
        outState.putString("OP_KEY", operationType);
        outState.putString("VAL1_KEY", val1Str);
        outState.putString("VAL2_KEY", val2Str);
    }

    }

