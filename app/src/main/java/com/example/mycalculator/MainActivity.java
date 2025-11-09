package com.example.mycalculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

import kotlin.text.MatchGroup;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    TextView input;
    TextView output;

    Button btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9;
    Button btnAdd,btnMinus,btnTimes,btnDivide;
    Button btnDot,btnEqual,btnAc,btnClear;
    Button btnOpenBracket,btnCloseBracket;

    Button btnSin,btnCos,btnTan,btnSqrt,btnPi,btnPow;

    LinearLayout scientificLayout;
    boolean isScientificVisible = false;

    LinearLayout linearLayout;
    ArrayList<String> historyList = new ArrayList<String>();



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


            input = findViewById(R.id.input);
            output = findViewById(R.id.output);

            assignId(btn1,R.id.btn1);
            assignId(btn2,R.id.btn2);
            assignId(btn3,R.id.btn3);
            assignId(btn4,R.id.btn4);
            assignId(btn5,R.id.btn5);
            assignId(btn6,R.id.btn6);
            assignId(btn7,R.id.btn7);
            assignId(btn8,R.id.btn8);
            assignId(btn9,R.id.btn9);

            assignId(btnAc,R.id.btnAc);
            assignId(btnAdd,R.id.btnPlus);
            assignId(btnMinus,R.id.btnMinus);
            assignId(btnTimes,R.id.btnTimes);
            assignId(btnDivide,R.id.btnDivide);
            assignId(btnDot,R.id.btnDot);
            assignId(btnEqual,R.id.btnEqual);
            assignId(btnClear,R.id.btnClear);
            assignId(btnSin, R.id.btnSin);
            assignId(btnCos, R.id.btnCos);
            assignId(btnTan, R.id.btnTan);
            assignId(btnSqrt, R.id.btnSqrt);
            assignId(btnOpenBracket,R.id.btnOpenBracket);
            assignId(btnCloseBracket,R.id.btnCloseBracket);
            assignId(btnPi, R.id.btnPi);
            assignId(btnPow, R.id.btnPow);


            scientificLayout = (LinearLayout) findViewById(R.id.scientificLayout);

        linearLayout=findViewById(R.id.buttonsContainer); /*findViewById() is used to “link” a view in your XML layout (like a Button, TextView, or LinearLayout)
                                                        to a variable in your Java code.
                                                        You must call it after setContentView(), inside onCreate(), because that’s when your layout actually exists in memory.
                                                        However , Functions are part of your Java/Kotlin code, not part of your layout.
                                                        They are created and compiled when your app is built — they don’t depend on the layout being loaded.*/


        ArrayList<String> historyList = (ArrayList<String>) new ArrayList<String>();


        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }


    }
    //a function to assign ids to the buttons
    public void assignId(Button btn,int id){
       btn = findViewById(id);
       btn.setOnClickListener(this);
    }
    @Override
    public void onClick(View view){
        Button button = (Button) view;  //cast the view to a button
        String buttonText = button.getText().toString();
        String DataToCalculate = input.getText().toString();

        if (DataToCalculate.equals("0") && !"Ac".equals(buttonText) && !"=".equals(buttonText)) {
            DataToCalculate = "";
        }
        switch (buttonText) {
            case "=":
                double result = calculate(DataToCalculate);
                output.setText(String.valueOf(result));
                input.setText(String.valueOf(result));

                historyList.add(DataToCalculate+"="+result);
                return;

            case "C":
                if (DataToCalculate.length() > 0) {
                    DataToCalculate = DataToCalculate.substring(0, DataToCalculate.length() - 1);
                }
                if (DataToCalculate.isEmpty()) {
                    DataToCalculate = "0";
                }
                break;

            case "Ac":
                input.setText("0");
                output.setText("0");
                return;
            case "Pi":
                if (!DataToCalculate.isEmpty()) {
                    char last = DataToCalculate.charAt(DataToCalculate.length() - 1);
                    if (Character.isDigit(last) || last == ')') {
                        DataToCalculate += "*" + Math.PI;
                        break;
                    }
                }
                DataToCalculate += String.valueOf(Math.PI);
                break;
            default:
                DataToCalculate = DataToCalculate + buttonText;
                break;
        }
        input.setText(DataToCalculate);   //update the data to calculate

    }
    public double calculate(String expression) {

        expression = expression.replace(" ", "");
        //handle whats inside the parenthesis first
        while (expression.contains("(")){
            int close = expression.indexOf(")");
            int open = expression.lastIndexOf("(",close); //when u reach the close bracket u start looking for "(" backward .
            String inside = expression.substring(open+1,close);   //we cut whats inside the brackets
            double innerResult = calculate(inside);  //recursively
            //handle sin.cos.tan.sqrt
            String before = expression.substring(0, open);
            String after = expression.substring(close + 1);

            // check if there’s a scientific function before '('
            if (before.endsWith("sin")) {
                innerResult = Math.sin(Math.toRadians(innerResult));
                before = before.substring(0, before.length() - 3);
            } else if (before.endsWith("cos")) {
                innerResult = Math.cos(Math.toRadians(innerResult));
                before = before.substring(0, before.length() - 3);
            } else if (before.endsWith("tan")) {
                innerResult = Math.tan(Math.toRadians(innerResult));
                before = before.substring(0, before.length() - 3);
            } else if (before.endsWith("√")) {
                innerResult = Math.sqrt(innerResult);
                before = before.substring(0, before.length() - 1);
            }

            expression = expression.substring(0,open)+innerResult+expression.substring(close+1);  //update the new expression
        }
         if (expression.contains("^")) {
            int powIndex = expression.indexOf("^");

            try {
                // Split left and right parts of the ^
                double base = Double.parseDouble(expression.substring(0, powIndex));
                double exponent = Double.parseDouble(expression.substring(powIndex + 1));

                return Math.pow(base, exponent);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }


        ArrayList<Double> numbers = new ArrayList<Double>();  //save the numbers from the expression to an array
        ArrayList<Character> operators = new ArrayList<Character>();  //save the operators from the expression to an array

        String num ="";
        for (char c : expression.toCharArray()) {   //convert the expression to an array of characters  and loop it through each element
            if (Character.isDigit(c) || c == '.') {
                num += c;  // keep adding only digits to num
            } else if ("/*+-".indexOf(c) >= 0) {
                if (!num.isEmpty()) {
                    numbers.add(Double.parseDouble(num)); // now add the whole number (for example 25 +3 , when we get t + , we add 25 to numbers , and then we reset num so later we add 3
                    num = ""; // reset for next number
                }
                operators.add(c);
            }
        }
        if (!num.isEmpty()) numbers.add(Double.parseDouble(num));  //add the last number after the operator

            //handle * and / second
            for (int i = 0; i < operators.size(); i++) {
                char op = operators.get(i);
                if (op == '*' || op == '/') {    //handle only / and *
                    double res = (op == '*') ? numbers.get(i) * numbers.get(i + 1)
                            : numbers.get(i) / numbers.get(i + 1);
                    numbers.set(i, res); //update the numbers array list
                    numbers.remove(i + 1);  //remove the next number cuz it was calculated
                    operators.remove(i);   //remove its index
                    i--;
                }
            }
            //now after we calculated * and / and we updated the numbers array ( no * or / ) , we can now :
            //handle + and -
            double result = numbers.get(0);
            for (int i = 0; i < operators.size(); i++) {
                char op = operators.get(i);
                if (op == '+') result += numbers.get(i + 1);
                else if (op == '-') result -= numbers.get(i + 1);
            }

            return result;
        }
    @Override  //building the menu + what to show on it
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);  //convert menu to an actuall java class
        return true;
    }

    @Override  //Quand tu cliques sur un élément du menu, Android appelle automatiquement la fonction :
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id= item.getItemId(); //on récupère l’ID de l’élément cliqué
        if (id == R.id.standard) { // Standard mode menu item
            if (isScientificVisible) {
                scientificLayout.setVisibility(View.GONE);
                isScientificVisible = false;

                Snackbar.make(linearLayout, "Standard Mode Active!", Snackbar.LENGTH_LONG).setTextColor(Color.WHITE)
                        .setAction("Cancel", new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                scientificLayout.setVisibility(View.VISIBLE);
                                isScientificVisible = true;

                                Snackbar.make(linearLayout, "Scientific Mode Restored!", Snackbar.LENGTH_SHORT)
                                        .setBackgroundTint(Color.DKGRAY)
                                        .setTextColor(Color.GREEN)
                                        .show();
                            }
                        })
                        .setActionTextColor(Color.RED)
                        .setBackgroundTint(Color.DKGRAY)
                        .show();
            } else {
                Snackbar.make(linearLayout, "Already in Standard Mode!", Snackbar.LENGTH_SHORT)
                        .setBackgroundTint(Color.DKGRAY)
                        .setTextColor(Color.LTGRAY)
                        .show();
            }

            return true;
        }else if (id == R.id.history){
            Intent intent = new Intent(this,HistoryActivity.class);
            intent.putExtra("historyList",historyList);
            startActivity(intent);
        }

        else if (id == R.id.scientifique) {
            isScientificVisible = !isScientificVisible;   //toggle the scientific layout
            scientificLayout.setVisibility(isScientificVisible ? View.VISIBLE : View.GONE);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

