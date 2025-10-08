package com.example.myapplication1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;



public class BMICalcActivity extends AppCompatActivity {
    EditText weight;
    EditText height;
    EditText result;
    Spinner categoryDropdown;
    TextView category;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bmi);

        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        result = findViewById(R.id.bmi_result);
        Button btn = findViewById(R.id.button);
        categoryDropdown = findViewById(R.id.spinner4);
        category = findViewById(R.id.textView4);


        ArrayAdapter<CharSequence> adapter1 = ArrayAdapter.createFromResource(
                this,
                R.array.dropdownList,
                android.R.layout.simple_spinner_item
        );
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categoryDropdown.setAdapter(adapter1);

        categoryDropdown.setSelection(1);

        categoryDropdown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i == 0){
                    Intent intent = new Intent(BMICalcActivity.this, MainActivity.class);
                    startActivity(intent);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String weightInput = weight.getText().toString();
                String heightInput = height.getText().toString();

                if (!weightInput.isEmpty() && !heightInput.isEmpty()) {
                    float fweight = Float.parseFloat(weightInput);
                    float fheight = Float.parseFloat(heightInput);

                    BMICalc BMIInstance = new BMICalc(fheight, fweight);
                    float bmi = BMIInstance.calculate_bmi();
                    category.setText(BMIInstance.displaycategory(bmi));
                    result.setText(String.format(("%.2f"), bmi));

                }

            }
        });


    }
}