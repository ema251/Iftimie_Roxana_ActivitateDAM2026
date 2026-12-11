package com.example.seminar2;

import android.os.Bundle;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static ArrayList<Frigider> listaFrigidere=new ArrayList<>();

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
    }

    public void deschideAdaugare(View view) {
        Intent it = new Intent(this, ActivitateAdaugare.class);
        startActivityForResult(it, 1);
    }

    public void deschideAdaugareAI(View view) {
        Intent it = new Intent(this, ActivitateAdaugareAI.class);
        startActivityForResult(it, 1);
    }

    public void deschideLista(View view) {
        Intent it = new Intent(this, ActivitateLista.class);
        startActivity(it);
    }

    public void deschideFavorite(View view) {
        Intent it = new Intent(this, ActivitateFavorite.class);
        startActivity(it);
    }

    public void deschideSetari(View view) {
        Intent it = new Intent(this, ActivitateSetari.class);
        startActivity(it);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Setari.aplica(this);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            Frigider frigider = data.getParcelableExtra("frigider");
            if (frigider == null) return;
            listaFrigidere.add(frigider);

            TextView tv = findViewById(R.id.rezultat_TV);
            tv.setText(frigider.toString());
            Toast.makeText(this, "Frigider adaugat. Total: " + listaFrigidere.size(), Toast.LENGTH_LONG).show();
        }
    }


}