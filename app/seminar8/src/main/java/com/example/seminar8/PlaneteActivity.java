package com.example.seminar8;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class PlaneteActivity extends AppCompatActivity {
    private List<Planeta> lista;
    private List<Bitmap> imagini=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_planete);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        List<String> linkuriImagini=new ArrayList<>();
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/4/4a/Mercury_in_true_color.jpg/250px-Mercury_in_true_color.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/Venus-real_color.jpg/250px-Venus-real_color.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/9/97/The_Earth_seen_from_Apollo_17.jpg/250px-The_Earth_seen_from_Apollo_17.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/0/02/OSIRIS_Mars_true_color.jpg/250px-OSIRIS_Mars_true_color.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/2/2b/Jupiter_and_its_shrunken_Great_Red_Spot.jpg/250px-Jupiter_and_its_shrunken_Great_Red_Spot.jpg");

        Executor executor= Executors.newSingleThreadExecutor();
        Handler handler= new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for(String link:linkuriImagini) {
                    HttpURLConnection con = null;
                    try {
                        URL url=new URL(link);
                        con= (HttpURLConnection) url.openConnection();
                        InputStream is= con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (IOException e) {
                        imagini.add(null);
                        e.printStackTrace();
                    } finally {
                        if (con != null) {
                            con.disconnect();
                        }
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista=new ArrayList<>();
                        lista.add(new Planeta(imagini.get(0), "https://ro.wikipedia.org/wiki/Mercur_(planet%C4%83)", "Mercur - cea mai mica planeta si cea mai apropiata de Soare"));
                        lista.add(new Planeta(imagini.get(1), "https://ro.wikipedia.org/wiki/Venus", "Venus - cea mai fierbinte planeta din Sistemul Solar"));
                        lista.add(new Planeta(imagini.get(2), "https://ro.wikipedia.org/wiki/P%C4%83m%C3%A2nt", "Pamant - singura planeta cunoscuta pe care exista viata"));
                        lista.add(new Planeta(imagini.get(3), "https://ro.wikipedia.org/wiki/Marte_(planet%C4%83)", "Marte - planeta rosie"));
                        lista.add(new Planeta(imagini.get(4), "https://ro.wikipedia.org/wiki/Jupiter_(planet%C4%83)", "Jupiter - cea mai mare planeta din Sistemul Solar"));

                        ListView lv=findViewById(R.id.imagini);
                        PlanetaAdapter adapter=new PlanetaAdapter(getApplicationContext(), R.layout.planeta_layout, lista);
                        lv.setAdapter(adapter);
                    }
                });
            }
        });

        ListView lv=findViewById(R.id.imagini);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it=new Intent(getApplicationContext(), WebViewActivity.class);
                it.putExtra("link", lista.get(i).getLink());
                startActivity(it);
            }
        });
    }

}
