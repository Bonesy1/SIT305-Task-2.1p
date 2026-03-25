package com.example.unitconversiontool;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.view.View;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    Spinner unitSelectorSpinner;
    Spinner fromUnitSpinner;
    Spinner toUnitSpinner;
    EditText fromTextNumberDecimal;
    EditText toTextNumberDecimal;
    Button convertButton;


    //hash map idea from Gemini, as nested switch cases was going to be inefficient
    private static final Map<String, Double> currencyRates = new HashMap<>() {{
        put("USD", 1.0);
        put("AUD", 1.55);
        put("EUR", 0.92);
        put("GBP", 0.78);
        put("JPY", 148.5);
    }};

    private static final Map<String, Double> distanceRates = new HashMap<>() {{
        put("Kilometre", 1.0);
        put("Nautical Mile", 0.5399);
    }};

    private static final Map<String, Double> fuelRates = new HashMap<>() {{
        put("MPG", 1.0);
        put("km/L", 0.425);
    }};
    //again from Gemini
    private double convertTemperature(double val, String from, String to) {
        // 1. Convert everything to Celsius first
        double celsius = val;
        if (from.equals("Fahrenheit")) celsius = (val - 32) * 5/9;
        else if (from.equals("Kelvin")) celsius = val - 273.15;

        // 2. Convert Celsius to target
        if (to.equals("Fahrenheit")) return (celsius * 9/5) + 32;
        if (to.equals("Kelvin")) return celsius + 273.15;
        return celsius; // return Celsius if toUnit is Celsius
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //establish variables
        unitSelectorSpinner = findViewById(R.id.unitSelectorSpinner);
        fromUnitSpinner = findViewById(R.id.fromUnitSpinner);
        toUnitSpinner = findViewById(R.id.toUnitSpinner);
        fromTextNumberDecimal = findViewById(R.id.fromTextNumberDecimal);
        toTextNumberDecimal = findViewById(R.id.toTextNumberDecimal);
        convertButton = findViewById(R.id.convertButton);
        //edit text entry field to be unfocusable and unclickable
        toTextNumberDecimal.setFocusable(false);
        toTextNumberDecimal.setCursorVisible(false);

        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
                public void onClick(View v) {//TODO implement conversion
                //idea, do all conversions to USD then back to new unit, using USD as a reference
                //get the selected units
                String fromUnit = fromUnitSpinner.getSelectedItem().toString();
                String toUnit = toUnitSpinner.getSelectedItem().toString();
                //from here down written by Gemini
                String category = unitSelectorSpinner.getSelectedItem().toString();

                // 1. Get the input value safely
                String inputStr = fromTextNumberDecimal.getText().toString();
                if (inputStr.isEmpty()) return;
                double inputValue = Double.parseDouble(inputStr);

                double result = 0;

                // 2. Perform conversion based on category
                if (category.equals("Currency")) {
                    // Convert input to USD, then USD to target
                    double valueInUSD = inputValue / currencyRates.get(fromUnit);
                    result = valueInUSD * currencyRates.get(toUnit);

                } else if (category.equals("Distance")) {
                    double valueInKM = inputValue / distanceRates.get(fromUnit);
                    result = valueInKM * distanceRates.get(toUnit);

                } else if (category.equals("Temperature")) {
                    // Temperature is tricky because it uses addition, not just multiplication
                    result = convertTemperature(inputValue, fromUnit, toUnit);

                } else if (category.equals("Fuel Efficiency")) {
                    double valueInMPG = inputValue / fuelRates.get(fromUnit);
                    result = valueInMPG * fuelRates.get(toUnit);
                }
                    // 3. Display the result
                    toTextNumberDecimal.setText(String.format("%.2f", result));
                }

        });
        // this section was typed, but the idea came from asking Gemini how to add elements to a spinner
        List<String> unitSelectorUnits = new ArrayList<>();
        unitSelectorUnits.add("Currency");
        unitSelectorUnits.add("Fuel Efficiency");
        unitSelectorUnits.add("Distance");
        unitSelectorUnits.add("Temperature");

        ArrayAdapter<String> unitSelectorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, unitSelectorUnits);
        unitSelectorSpinner.setAdapter(unitSelectorAdapter);
        //here down was generated by Gemini, with tweaks to suit the task rubric
        // Add the listener to detect when the category (Currency, Distance, etc.) changes
        unitSelectorSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                // Get the name of the selected category
                String selectedCategory = parent.getItemAtPosition(position).toString();

                // Create the list for the sub-units
                List<String> subUnits = new ArrayList<>();

                // Fill the list based on selection
                if (selectedCategory.equals("Currency")) {
                    subUnits.add("USD");
                    subUnits.add("AUD");
                    subUnits.add("EUR");
                    subUnits.add("GBP");
                    subUnits.add("JPY");
                } else if (selectedCategory.equals("Distance")) {
                    subUnits.add("Kilometre");
                    subUnits.add("Nautical Mile");
                } else if (selectedCategory.equals("Temperature")) {
                    subUnits.add("Celsius");
                    subUnits.add("Fahrenheit");
                    subUnits.add("Kelvin");
                } else if (selectedCategory.equals("Fuel Efficiency")) {
                    subUnits.add("km/L");
                    subUnits.add("MPG");
                }
                // Create an adapter for the from/to spinners
                ArrayAdapter<String> subUnitAdapter = new ArrayAdapter<>(MainActivity.this,
                        android.R.layout.simple_spinner_item, subUnits);
                subUnitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                // Apply to both spinners
                fromUnitSpinner.setAdapter(subUnitAdapter);
                toUnitSpinner.setAdapter(subUnitAdapter);
            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });
    }
}