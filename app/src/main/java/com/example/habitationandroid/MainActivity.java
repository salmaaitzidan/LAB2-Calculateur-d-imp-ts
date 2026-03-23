package com.example.habitationandroid;
import androidx.appcompat.app.AppCompatActivity;

import android.support.v4.os.IResultReceiver2;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.CheckBox;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    private EditText surfaceInput, piecesInput, nameInput, adresseInput;
    private  CheckBox piscineCheckbox;
    private TextView resultView1, resultView2, resultView3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        nameInput = findViewById(R.id.input_name);
        adresseInput = findViewById(R.id.input_adresse);
        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);
        resultView1 = findViewById(R.id.result1);
        resultView2 = findViewById(R.id.result2);
        resultView3 = findViewById(R.id.result3);


        findViewById(R.id.button_calcul).setOnClickListener(v -> calculer());
    }

    private void calculer() {
        double surface = Double.parseDouble(surfaceInput.getText().toString());
        int pieces = Integer.parseInt(piecesInput.getText().toString());
        boolean piscine = piscineCheckbox.isChecked();


        double impotBase = surface * 2;
        double supplement = pieces * 50 + (piscine ? 100 : 0);
        double total = impotBase + supplement;


        resultView1.setText("Impôt de Base : " + impotBase + " DH");
        resultView2.setText("Impôt Supplémentaire : " + supplement + " DH");
        resultView3.setText("Impôt total : " + total + " DH");
    }
}

