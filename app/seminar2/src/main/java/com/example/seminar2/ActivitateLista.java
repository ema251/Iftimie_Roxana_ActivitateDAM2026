package com.example.seminar2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitateLista extends AppCompatActivity {

    private FrigiderAdapter adapter;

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

        adapter = new FrigiderAdapter(this, R.layout.frigider_layout, MainActivity.listaFrigidere);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent it = new Intent(this, ActivitateAdaugare.class);
            it.putExtra("frigider", MainActivity.listaFrigidere.get(position));
            it.putExtra("pozitie", position);
            startActivityForResult(it, 2);
        });

        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            Frigider sters = MainActivity.listaFrigidere.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Sters: " + sters.getMarca(), Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2 && resultCode == RESULT_OK && data != null) {
            Frigider modificat = data.getParcelableExtra("frigider");
            int pozitie = data.getIntExtra("pozitie", -1);
            if (modificat == null || pozitie < 0) return;

            Frigider selectat = MainActivity.listaFrigidere.get(pozitie);
            selectat.setMarca(modificat.getMarca());
            selectat.setPret(modificat.getPret());
            selectat.setCapacitate(modificat.getCapacitate());
            selectat.setClasa(modificat.getClasa());
            selectat.setCuloare(modificat.getCuloare());
            selectat.setNoFrost(modificat.isNoFrost());
            selectat.setSmart(modificat.isSmart());
            selectat.setRating(modificat.getRating());

            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Frigider modificat", Toast.LENGTH_SHORT).show();
        }
    }
}
