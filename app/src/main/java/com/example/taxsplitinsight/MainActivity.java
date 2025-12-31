package com.example.taxsplitinsight;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editIncome, editTaxPercent;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editIncome = findViewById(R.id.editIncome);
        editTaxPercent = findViewById(R.id.editTaxPercent);
        textResult = findViewById(R.id.textTaxResult);
        btnCopy = findViewById(R.id.btnCopyTax);
        btnShare = findViewById(R.id.btnShareTax);

        findViewById(R.id.btnCalculateTax).setOnClickListener(v -> calculateTax());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetTax).setOnClickListener(v -> reset());
    }

    private void calculateTax() {
        String incomeStr = editIncome.getText().toString().trim();
        String taxStr = editTaxPercent.getText().toString().trim();

        if (incomeStr.isEmpty() || taxStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double income = Double.parseDouble(incomeStr);
        double taxPercent = Double.parseDouble(taxStr);

        if (income <= 0 || taxPercent < 0) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            return;
        }

        double taxAmount = income * taxPercent / 100.0;
        double incomeAfterTax = income - taxAmount;
        double taxRatio = taxAmount / income;

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Tax amount: " + df.format(taxAmount) + "\n" +
                        "Income after tax: " + df.format(incomeAfterTax) + "\n" +
                        "Tax ratio: " + df.format(taxRatio);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("TaxSplitInsight", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editIncome.setText("");
        editTaxPercent.setText("");
        textResult.setText("Tax calculation result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
