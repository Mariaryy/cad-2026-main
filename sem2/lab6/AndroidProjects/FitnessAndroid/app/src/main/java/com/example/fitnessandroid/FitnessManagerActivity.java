package com.example.fitnessandroid;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class FitnessManagerActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FitnessAdapter adapter;
    private String authHeader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fitness_manager);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        authHeader = getIntent().getStringExtra("authHeader");
        loadClients();
    }

    private void loadClients() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://localhost:8080/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        FitnessApi api = retrofit.create(FitnessApi.class);
        Call<List<FitnessClient>> call = api.getClients("Basic " + authHeader);

        call.enqueue(new Callback<List<FitnessClient>>() {
            @Override
            public void onResponse(Call<List<FitnessClient>> call,
                                   Response<List<FitnessClient>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<FitnessClient> clients = response.body();
                    adapter = new FitnessAdapter(clients);
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(FitnessManagerActivity.this,
                            "Ошибка загрузки", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<FitnessClient>> call, Throwable t) {
                Log.e("FitnessManagerActivity", "Ошибка загрузки", t);
                Toast.makeText(FitnessManagerActivity.this,
                        "Сервер недоступен: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}