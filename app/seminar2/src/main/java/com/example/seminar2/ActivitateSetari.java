package com.example.seminar2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitateSetari extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_setari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SharedPreferences sp = getSharedPreferences("setari", MODE_PRIVATE);
        EditText marimeET = findViewById(R.id.marime_ET);
        marimeET.setText(String.valueOf(sp.getInt("marime", 16)));

        Spinner culoareSP = findViewById(R.id.culoare_SP);
        String culoare = sp.getString("culoare", "Negru");
        for (int i = 0; i < culoareSP.getCount(); i++) {
            if (culoareSP.getItemAtPosition(i).toString().equals(culoare)) {
                culoareSP.setSelection(i);
                break;
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Setari.aplica(this);
    }

    public void salveazaSetari(View view) {
        EditText marimeET = findViewById(R.id.marime_ET);
        Spinner culoareSP = findViewById(R.id.culoare_SP);

        if (marimeET.getText().toString().isEmpty()) {
            Toast.makeText(this, "Introdu marimea", Toast.LENGTH_SHORT).show();
            return;
        }

        int marime = Integer.parseInt(marimeET.getText().toString());
        String culoare = culoareSP.getSelectedItem().toString();

        SharedPreferences sp = getSharedPreferences("setari", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putInt("marime", marime);
        editor.putString("culoare", culoare);
        editor.apply();

        Toast.makeText(this, "Setari salvate", Toast.LENGTH_SHORT).show();
        Setari.aplica(this);
    }
}
