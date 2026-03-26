package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory;
    private Spinner spinnerFrom;
    private Spinner spinnerTo;
    private EditText etInput;
    private Button btnConvert;
    private TextView tvResult;

    private final List<String> categories = Arrays.asList("Currency", "Fuel", "Temperature");
    private final List<String> currencyUnits = Arrays.asList("USD", "AUD", "EUR", "JPY", "GBP");
    private final List<String> fuelUnits = Arrays.asList("mpg", "km/L", "gallon(US)", "liter", "nautical mile", "kilometer");
    private final List<String> temperatureUnits = Arrays.asList("Celsius", "Fahrenheit", "Kelvin");

    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.####");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        etInput = findViewById(R.id.etInput);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);

        setupSpinner(spinnerCategory, categories);
        updateUnitSpinners("Currency");

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCategory = categories.get(position);
                updateUnitSpinners(selectedCategory);
                tvResult.setText("Result will appear here");
                etInput.setText("");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });

        btnConvert.setOnClickListener(v -> performConversion());
    }

    private void setupSpinner(Spinner spinner, List<String> items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void updateUnitSpinners(String category) {
        if (category.equals("Currency")) {
            setupSpinner(spinnerFrom, currencyUnits);
            setupSpinner(spinnerTo, currencyUnits);
        } else if (category.equals("Fuel")) {
            setupSpinner(spinnerFrom, fuelUnits);
            setupSpinner(spinnerTo, fuelUnits);
        } else if (category.equals("Temperature")) {
            setupSpinner(spinnerFrom, temperatureUnits);
            setupSpinner(spinnerTo, temperatureUnits);
        }
    }

    private void performConversion() {
        String category = spinnerCategory.getSelectedItem().toString();
        String fromUnit = spinnerFrom.getSelectedItem().toString();
        String toUnit = spinnerTo.getSelectedItem().toString();
        String inputText = etInput.getText().toString().trim();

        if (inputText.isEmpty()) {
            etInput.setError("Please enter a value");
            showToast("Input cannot be empty");
            return;
        }

        double inputValue;
        try {
            inputValue = Double.parseDouble(inputText);
        } catch (NumberFormatException e) {
            etInput.setError("Please enter a valid number");
            showToast("Invalid numeric input");
            return;
        }

        if (fromUnit.equals(toUnit)) {
            tvResult.setText("Result: " + decimalFormat.format(inputValue) + " " + toUnit);
            showToast("Identity conversion: same unit selected");
            return;
        }

        if (!category.equals("Temperature") && inputValue < 0) {
            etInput.setError("Negative values are not allowed for this category");
            showToast("Negative values are not allowed for Currency or Fuel conversions");
            return;
        }

        Double convertedValue = null;

        if (category.equals("Currency")) {
            convertedValue = convertCurrency(fromUnit, toUnit, inputValue);
        } else if (category.equals("Fuel")) {
            convertedValue = convertFuel(fromUnit, toUnit, inputValue);
        } else if (category.equals("Temperature")) {
            convertedValue = convertTemperature(fromUnit, toUnit, inputValue);
        }

        if (convertedValue == null) {
            tvResult.setText("Result: Unsupported conversion");
            showToast("This conversion pair is not supported");
        } else {
            tvResult.setText("Result: " + decimalFormat.format(convertedValue) + " " + toUnit);
        }
    }

    private double convertCurrency(String from, String to, double value) {
        double usdValue;

        switch (from) {
            case "USD":
                usdValue = value;
                break;
            case "AUD":
                usdValue = value / 1.55;
                break;
            case "EUR":
                usdValue = value / 0.92;
                break;
            case "JPY":
                usdValue = value / 148.50;
                break;
            case "GBP":
                usdValue = value / 0.78;
                break;
            default:
                usdValue = value;
                break;
        }

        switch (to) {
            case "USD":
                return usdValue;
            case "AUD":
                return usdValue * 1.55;
            case "EUR":
                return usdValue * 0.92;
            case "JPY":
                return usdValue * 148.50;
            case "GBP":
                return usdValue * 0.78;
            default:
                return usdValue;
        }
    }

    private Double convertFuel(String from, String to, double value) {
        if (from.equals("mpg") && to.equals("km/L")) {
            return value * 0.425;
        } else if (from.equals("km/L") && to.equals("mpg")) {
            return value / 0.425;
        } else if (from.equals("gallon(US)") && to.equals("liter")) {
            return value * 3.785;
        } else if (from.equals("liter") && to.equals("gallon(US)")) {
            return value / 3.785;
        } else if (from.equals("nautical mile") && to.equals("kilometer")) {
            return value * 1.852;
        } else if (from.equals("kilometer") && to.equals("nautical mile")) {
            return value / 1.852;
        } else {
            return null;
        }
    }

    private Double convertTemperature(String from, String to, double value) {
        if (from.equals("Celsius") && to.equals("Fahrenheit")) {
            return (value * 1.8) + 32;
        } else if (from.equals("Fahrenheit") && to.equals("Celsius")) {
            return (value - 32) / 1.8;
        } else if (from.equals("Celsius") && to.equals("Kelvin")) {
            return value + 273.15;
        } else if (from.equals("Kelvin") && to.equals("Celsius")) {
            return value - 273.15;
        } else if (from.equals("Fahrenheit") && to.equals("Kelvin")) {
            return ((value - 32) / 1.8) + 273.15;
        } else if (from.equals("Kelvin") && to.equals("Fahrenheit")) {
            return ((value - 273.15) * 1.8) + 32;
        } else {
            return null;
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
