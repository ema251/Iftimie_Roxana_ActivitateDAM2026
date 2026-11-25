package com.example.seminar2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitateLista extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_lista);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lv = findViewById(R.id.frigidere_LV);

        // ArrayAdapter foloseste automat toString() din clasa Frigider
        ArrayAdapter<Frigider> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, MainActivity.listaFrigidere);
        lv.setAdapter(adapter);

        // click simplu -> afisam obiectul intr-un Toast
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Frigider frigider = MainActivity.listaFrigidere.get(position);
            Toast.makeText(this, frigider.toString(), Toast.LENGTH_LONG).show();
        });

        // click lung -> stergem obiectul din lista si din ListView
        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            Frigider sters = MainActivity.listaFrigidere.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Sters: " + sters.getMarca(), Toast.LENGTH_SHORT).show();
            return true;
        });
    }
}
