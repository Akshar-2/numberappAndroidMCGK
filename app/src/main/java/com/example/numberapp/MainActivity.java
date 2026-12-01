package com.example.numberapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNum;
    RadioGroup rgOptions;
    RadioButton rbOddEven, rbPosNeg, rbSquare, rbFactorial;
    Button btnClick;
    TextView tvAns;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum = findViewById(R.id.etNum);
        rgOptions = findViewById(R.id.rgOptions);
        rbOddEven = findViewById(R.id.rbOddEven);
        rbPosNeg = findViewById(R.id.rbPosNeg);
        rbSquare = findViewById(R.id.rbSquare);
        rbFactorial = findViewById(R.id.rbFactorial);
        btnClick = findViewById(R.id.btnClick);
        tvAns = findViewById(R.id.tvAns);

        btnClick.setOnClickListener(v -> {

            String s = etNum.getText().toString().trim();
            if (s.isEmpty()) {
                Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show();
                return;
            }

            int num = Integer.parseInt(s);
            String result = "";

            // Check which RadioButton is selected
            if (rbOddEven.isChecked()) {
                // 1) Odd or Even
                if (num % 2 == 0)
                    result = num + " is Even";
                else
                    result = num + " is Odd";

            } else if (rbPosNeg.isChecked()) {
                // 2) Positive or Negative
                if (num > 0)
                    result = num + " is Positive";
                else if (num < 0)
                    result = num + " is Negative";
                else
                    result = num + " is Zero";

            } else if (rbSquare.isChecked()) {
                // 3) Square
                int sq = num * num;
                result = "Square of " + num + " is " + sq;

            } else if (rbFactorial.isChecked()) {
                // 4) Factorial
                if (num < 0) {
                    result = "Factorial not defined for Negative";
                } else {
                    long fact = 1;
                    for (int i = 1; i <= num; i++) {
                        fact = fact * i;
                    }
                    result = "Factorial of " + num + " is " + fact;
                }
            }

            tvAns.setText(result);
        });
    }
}