package com.example.seminar2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class ActivitateAdaugare extends AppCompatActivity {

    private int pozitie = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_adaugare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent it = getIntent();
        Frigider frigider = it.getParcelableExtra("frigider");
        if (frigider != null) {
            pozitie = it.getIntExtra("pozitie", -1);
            completeazaCampuri(frigider);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Setari.aplica(this);
    }

    private void completeazaCampuri(Frigider frigider) {
        EditText marcaET = findViewById(R.id.marca_ET);
        EditText pretET = findViewById(R.id.pret_ET);
        EditText capacitateET = findViewById(R.id.capacitate_ET);
        Spinner clasaSP = findViewById(R.id.clasa_SP);
        RadioGroup culoareRG = findViewById(R.id.culoare_RG);
        CheckBox noFrostCB = findViewById(R.id.noFrost_CB);
        Switch smartSW = findViewById(R.id.smart_SW);
        RatingBar ratingRTB = findViewById(R.id.rating_RTB);

        marcaET.setText(frigider.getMarca());
        pretET.setText(String.valueOf(frigider.getPret()));
        capacitateET.setText(String.valueOf(frigider.getCapacitate()));

        for (int i = 0; i < clasaSP.getCount(); i++) {
            if (clasaSP.getItemAtPosition(i).toString().equals(frigider.getClasa())) {
                clasaSP.setSelection(i);
                break;
            }
        }

        for (int i = 0; i < culoareRG.getChildCount(); i++) {
            RadioButton rb = (RadioButton) culoareRG.getChildAt(i);
            if (rb.getText().toString().equals(frigider.getCuloare())) {
                rb.setChecked(true);
                break;
            }
        }

        noFrostCB.setChecked(frigider.isNoFrost());
        smartSW.setChecked(frigider.isSmart());
        ratingRTB.setRating(frigider.getRating());
    }

    private void scrieInFisier(Frigider frigider){
        try {
            FileOutputStream fos = openFileOutput("frigidere.txt", MODE_APPEND);
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            BufferedWriter bw = new BufferedWriter(osw);
            bw.write(frigider.toString());
            bw.newLine();
            bw.close();
        }

        catch(IOException e){
            e.printStackTrace();
        }
    }

    public void salveaza(View view) {
        EditText marcaET = findViewById(R.id.marca_ET);
        EditText pretET = findViewById(R.id.pret_ET);
        EditText capacitateET = findViewById(R.id.capacitate_ET);
        Spinner clasaSP = findViewById(R.id.clasa_SP);
        RadioGroup culoareRG = findViewById(R.id.culoare_RG);
        CheckBox noFrostCB = findViewById(R.id.noFrost_CB);
        Switch smartSW = findViewById(R.id.smart_SW);
        RatingBar ratingRTB = findViewById(R.id.rating_RTB);

        if (marcaET.getText().toString().isEmpty() || pretET.getText().toString().isEmpty()
                || capacitateET.getText().toString().isEmpty()) {
            Toast.makeText(this, "Completeaza toate campurile", Toast.LENGTH_SHORT).show();
            return;
        }

        String marca = marcaET.getText().toString();
        int pret = Integer.parseInt(pretET.getText().toString());
        int capacitate = Integer.parseInt(capacitateET.getText().toString());
        String clasa = clasaSP.getSelectedItem().toString();
        RadioButton rb = findViewById(culoareRG.getCheckedRadioButtonId());
        String culoare = rb.getText().toString();
        boolean noFrost = noFrostCB.isChecked();
        boolean smart = smartSW.isChecked();
        float rating = ratingRTB.getRating();

        Frigider frigider = new Frigider(marca, pret, capacitate, clasa,
                culoare, noFrost, smart, rating);

        if (pozitie == -1) {
            FrigiderDB.getInstanta(this).getFrigiderDao().insert(frigider);
            scrieInFisier(frigider);
        }

        Intent it = new Intent();
        it.putExtra("frigider", frigider);
        it.putExtra("pozitie", pozitie);
        setResult(RESULT_OK, it);
        finish();
    }
}
