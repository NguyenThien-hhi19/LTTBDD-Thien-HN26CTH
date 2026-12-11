
package com.example.usingrecyclerview;

import android.os.Bundle;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    LandScapeAdapter landScapeAdapter;
    ArrayList<LandScape> recyclerViewDatas;
    RecyclerView recyclerViewLandscape;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //3
        recyclerViewDatas = getDataForRecyclerView();

        //4
        recyclerViewLandscape = findViewById(R.id.recyclerLand);

        //5
        RecyclerView.LayoutManager layoutLinear = new LinearLayoutManager(this);
        recyclerViewLandscape.setLayoutManager(layoutLinear);

        //6
        landScapeAdapter = new LandScapeAdapter(this, recyclerViewDatas) {
            @NonNull
            @Override
            public ItemLandHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                return super.onCreateViewHolder(parent, viewType);
            }
        };

        //7
        recyclerViewLandscape.setAdapter(landScapeAdapter);
    }


    ArrayList<LandScape> getDataForRecyclerView() {

        ArrayList<LandScape> dsDuLieu = new ArrayList<LandScape>();

        LandScape landScape1 = new LandScape("Cột cờ Hà Nội", "hanoi");
        dsDuLieu.add(landScape1);

        dsDuLieu.add(new LandScape("Tháp Eiffel", "eiffel"));

        dsDuLieu.add(new LandScape("Đêm Hội An", "hoian"));

        return dsDuLieu;
    }

}

