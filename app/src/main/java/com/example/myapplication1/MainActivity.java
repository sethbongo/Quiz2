package com.example.myapplication1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.Arrays;
import java.util.List;
import java.util.Random;


public class MainActivity extends AppCompatActivity {

    Spinner dropdown;
    Spinner categoryDropdown;
    TextView dicenumber1, dicenumberfor1, dicenumber2, dicenumber3, dicenumberfor3, dicenumber4, total;
    ImageView image1, imagefor1, image2, image3, imagefor3, image4;
    Button btn;
    int numberOfDice;
    List<Integer> colors = Arrays.asList(Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW,
            Color.GRAY, Color.DKGRAY, Color.LTGRAY, Color.CYAN, Color.MAGENTA);
    Random random = new Random();
    int color_index;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dropdown = findViewById(R.id.spinner);
        dicenumber1 = findViewById(R.id.textview1);
        dicenumber2 = findViewById(R.id.textview2);
        dicenumberfor1 = findViewById(R.id.textviewfor1);
        dicenumber3 = findViewById(R.id.textview3);
        dicenumberfor3 = findViewById(R.id.textviewfor3);
        dicenumber4 = findViewById(R.id.textview4);
        total = findViewById(R.id.total);

        btn = findViewById(R.id.roll);
        image1 = findViewById(R.id.view1);
        imagefor1 = findViewById(R.id.viewforone);
        image2 = findViewById(R.id.view2);
        image3 = findViewById(R.id.view3);
        imagefor3 = findViewById(R.id.viewforthree);
        image4 = findViewById(R.id.view4);

        categoryDropdown = findViewById(R.id.spinner3);

        hideAllViews();

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.numberOfDice,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdown.setAdapter(adapter);

        ArrayAdapter<CharSequence> adapter1 = ArrayAdapter.createFromResource(
                this,
                R.array.dropdownList,
                android.R.layout.simple_spinner_item
        );
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categoryDropdown.setAdapter(adapter1);

        categoryDropdown.setSelection(0);

        categoryDropdown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i == 1){
                    Intent intent = new Intent(MainActivity.this, BMICalcActivity.class);
                    startActivity(intent);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        dropdown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                numberOfDice = i + 1;
                onSelect(i);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        btn.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View view) {

                finaldisplayer(numberOfDice);
            }
        });
    }

    private void hideAllViews() {
        image1.setVisibility(View.GONE);
        imagefor1.setVisibility(View.GONE);
        image2.setVisibility(View.GONE);
        image3.setVisibility(View.GONE);
        imagefor3.setVisibility(View.GONE);
        image4.setVisibility(View.GONE);

        dicenumber1.setVisibility(View.GONE);
        dicenumberfor1.setVisibility(View.GONE);
        dicenumber2.setVisibility(View.GONE);
        dicenumber3.setVisibility(View.GONE);
        dicenumberfor3.setVisibility(View.GONE);
        dicenumber4.setVisibility(View.GONE);
        total.setVisibility(View.GONE);
    }

    public int dice_number_finder() {

        return random.nextInt(6) + 1;
    }

    public void finaldisplayer(int amountOfDice) {
        hideAllViews();

        int totalValue = 0;

        switch (amountOfDice) {
            case 1:
                totalValue = textDisplay(displayer(dice_number_finder(), imagefor1), dicenumberfor1);
                break;
            case 2:
                totalValue += textDisplay(displayer(dice_number_finder(), image1), dicenumber1);
                totalValue += textDisplay(displayer(dice_number_finder(), image2), dicenumber2);
                break;
            case 3:
                totalValue += textDisplay(displayer(dice_number_finder(), image1), dicenumber1);
                totalValue += textDisplay(displayer(dice_number_finder(), image2), dicenumber2);
                totalValue += textDisplay(displayer(dice_number_finder(), imagefor3), dicenumberfor3);
                break;
            case 4:
                totalValue += textDisplay(displayer(dice_number_finder(), image1), dicenumber1);
                totalValue += textDisplay(displayer(dice_number_finder(), image2), dicenumber2);
                totalValue += textDisplay(displayer(dice_number_finder(), image3), dicenumber3);
                totalValue += textDisplay(displayer(dice_number_finder(), image4), dicenumber4);
                break;
        }

        if (amountOfDice > 0) {
            total.setVisibility(View.VISIBLE);
            total.setText("Total: " + totalValue);
        }
    }

    public int textDisplay(int number, TextView textframe) {
        textframe.setVisibility(View.VISIBLE);
        textframe.setText(String.valueOf(number));
        return number;
    }

    public int displayer(int index, ImageView view_to) {
        view_to.setVisibility(View.VISIBLE);
        color_index = random.nextInt(colors.size());

        view_to.setColorFilter(colors.get(color_index), PorterDuff.Mode.ADD);

        switch (index) {
            case 1:
                view_to.setImageResource(R.drawable.dice_six_faces_one);
                return 1;
            case 2:
                view_to.setImageResource(R.drawable.dice_six_faces_two);
                return 2;
            case 3:
                view_to.setImageResource(R.drawable.dice_six_faces_three);
                return 3;
            case 4:
                view_to.setImageResource(R.drawable.dice_six_faces_four);
                return 4;
            case 5:
                view_to.setImageResource(R.drawable.dice_six_faces_five);
                return 5;
            case 6:
                view_to.setImageResource(R.drawable.dice_six_faces_six);
                return 6;
            default:
                return -1;
        }
    }

    public void onSelect(int i) {
        hideAllViews();
    }

}