package com.example.tipcalculator;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {

    private EditText billAmount;
    private RadioGroup tipOptions;
    private CheckBox roundUp;
    private TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        tipOptions = findViewById(R.id.tipOptions);
        roundUp = findViewById(R.id.roundUp);
        tipResult = findViewById(R.id.tipResult);

        billAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        tipOptions.setOnCheckedChangeListener((group, checkedId) -> calculateTip());
        roundUp.setOnCheckedChangeListener((button, checked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        String amountText = billAmount.getText().toString();

        if (amountText.isEmpty() || amountText.equals(".")) {
            tipResult.setText("Tip Amount: $0.00");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            double percentage;

            int selectedId = tipOptions.getCheckedRadioButtonId();

            if (selectedId == R.id.tip18) {
                percentage = 0.18;
            } else if (selectedId == R.id.tip20) {
                percentage = 0.20;
            } else {
                percentage = 0.15;
            }

            double tip = amount * percentage;

            if (roundUp.isChecked()) {
                tip = Math.ceil(tip);
            }

            tipResult.setText(String.format(
                Locale.US, "Tip Amount: $%.2f", tip
            ));

        } catch (NumberFormatException e) {
            tipResult.setText("Tip Amount: $0.00");
        }
    }
}
