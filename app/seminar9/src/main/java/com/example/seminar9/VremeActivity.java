package com.example.seminar9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class VremeActivity extends AppCompatActivity {

    private static final String TAG = "VremeActivity";
    private static final String API_KEY = "n-am momentan";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void cautaVremea(View view) {
        EditText orasET = findViewById(R.id.oras_ET);
        Spinner zileSP = findViewById(R.id.zile_SP);
        TextView rezultatTV = findViewById(R.id.rezultat_TV);

        String oras = orasET.getText().toString();
        if (oras.isEmpty()) {
            Toast.makeText(this, "Completeaza numele orasului", Toast.LENGTH_SHORT).show();
            return;
        }

        String metoda = "1day";
        if (zileSP.getSelectedItem().toString().equals("5 zile")) {
            metoda = "5day";
        }
        String metodaAleasa = metoda;

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                String rezultat = "";
                try {
                    String link = "http://dataservice.accuweather.com/locations/v1/cities/search?apikey=" + API_KEY + "&q=" + oras;
                    URL url = new URL(link);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder builder = new StringBuilder("");
                    String linie;
                    while ((linie = reader.readLine()) != null) {
                        builder.append(linie);
                    }
                    reader.close();
                    conn.disconnect();

                    JSONArray vector = new JSONArray(builder.toString());
                    JSONObject obiect = vector.getJSONObject(0);
                    String cheieOras = obiect.getString("Key");
                    Log.d(TAG, "Cheie oras: " + cheieOras);
                    rezultat = "Cheie oras: " + cheieOras + "\n\n";

                    String linkVreme = "http://dataservice.accuweather.com/forecasts/v1/daily/" + metodaAleasa + "/" + cheieOras + "?apikey=" + API_KEY + "&metric=true";
                    URL urlVreme = new URL(linkVreme);
                    HttpURLConnection connVreme = (HttpURLConnection) urlVreme.openConnection();
                    BufferedReader readerVreme = new BufferedReader(new InputStreamReader(connVreme.getInputStream()));
                    StringBuilder builderVreme = new StringBuilder("");
                    while ((linie = readerVreme.readLine()) != null) {
                        builderVreme.append(linie);
                    }
                    readerVreme.close();
                    connVreme.disconnect();

                    JSONObject obiectVreme = new JSONObject(builderVreme.toString());
                    JSONArray zile = obiectVreme.getJSONArray("DailyForecasts");
                    for (int i = 0; i < zile.length(); i++) {
                        JSONObject zi = zile.getJSONObject(i);
                        JSONObject temperatura = zi.getJSONObject("Temperature");
                        double minim = temperatura.getJSONObject("Minimum").getDouble("Value");
                        double maxim = temperatura.getJSONObject("Maximum").getDouble("Value");
                        rezultat += "Ziua " + (i + 1) + ": minim " + minim + " C, maxim " + maxim + " C\n";
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    rezultat = "Eroare la conectare";
                } catch (JSONException e) {
                    e.printStackTrace();
                    rezultat = "Eroare la parsarea JSON";
                }

                String rezultatFinal = rezultat;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        rezultatTV.setText(rezultatFinal);
                    }
                });
            }
        });
    }
}
