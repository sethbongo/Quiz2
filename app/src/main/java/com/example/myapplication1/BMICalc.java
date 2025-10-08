package com.example.myapplication1;
import android.annotation.SuppressLint;
import java.util.Arrays;
import java.util.List;

public class BMICalc {
    float height;
    float weight;
    float bmi;

    public BMICalc (float heights, float weights){
        this.height = heights;
        this.weight = weights;
    }

    public float calculate_bmi (){
        if (weight > 0 && height > 0){
            bmi = weight  / (height * height);
            return bmi;
        }else{
            return -1;
        }
    }

    public String displaycategory (float bmi){
        if (bmi <= 15){
            return "Very severely underweight";
        } else if (bmi <= 16) {
            return "Severely underweight";
        } else if(bmi <= 18.5){
            return "Underweight";
        } else if (bmi <= 25) {
            return "Normal";
        } else if (bmi <= 30) {
            return "Overweight";
        } else if (bmi <= 35) {
            return "Obese Class I";
        } else if (bmi <= 40){
            return "Obese Class II";
        } else {
            return "Obese Class III";
        }
    }

}