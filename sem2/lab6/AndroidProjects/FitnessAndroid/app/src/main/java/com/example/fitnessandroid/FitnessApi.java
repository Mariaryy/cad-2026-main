package com.example.fitnessandroid;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;

public interface FitnessApi {

    @GET("api")
    Call<List<FitnessClient>> getClients(@Header("Authorization") String auth);
}