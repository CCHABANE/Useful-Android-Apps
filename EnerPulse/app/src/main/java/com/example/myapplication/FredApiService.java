package com.example.myapplication;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface FredApiService {
    @GET("fred/series/observations")
    Call<FredResponse> getCommodityPrices(
            @Query("series_id") String seriesId,
            @Query("api_key") String apiKey,
            @Query("file_type") String fileType
    );
}