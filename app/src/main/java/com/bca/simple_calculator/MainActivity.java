package com.bca.simple_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import javax.xml.transform.Result;

public class MainActivity extends AppCompatActivity {
    EditText etNum1, etNum2;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);

        btnAdd = findViewById(R.id.btnAdd);
        btnDiv = findViewById(R.id.btnDiv);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);

        tvResult = findViewById(R.id.tvResult);
        //addition
        btnAdd.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                if(!validateInputs()){
                    return;
                }
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double result = n1+n2;
                tvResult.setText("Result: "+result);
            }
        });
        //multiply
        btnMul.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                if(!validateInputs()){
                    return;
                }
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double result = n1*n2;
                tvResult.setText("Result: "+result);
            }
        });
        //divide
        btnDiv.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                if(!validateInputs()){
                    return;
                }
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double result = n1/n2;
                tvResult.setText("Result: "+result);
            }
        });
        //substraction
        btnSub.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                if(!validateInputs()){
                    return;
                }
                double n1 = Double.parseDouble(etNum1.getText().toString());
                double n2 = Double.parseDouble(etNum2.getText().toString());
                double result = n1-n2;
                tvResult.setText("Result: "+result);
            }
        });
    }
    private boolean validateInputs(){
        if(etNum1.getText().toString().isEmpty()){
            etNum1.setError("enter first number");
            return false;
        }
        if(etNum2.getText().toString().isEmpty()){
            etNum2.setError("enter second number");
            return false;
        }

        return true;
    }
}
