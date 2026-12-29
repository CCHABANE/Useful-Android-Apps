package com.example.myapplication;
import com.google.gson.annotations.SerializedName;
import java.util.List;
public class FredResponse {
    @SerializedName("observations")
    private List<Observation> observations;
    public List<Observation> getObservations() {
        return observations;
    }
    public static class Observation {
        @SerializedName("value")
        private String value;
        public String getValue() {
            return value;
        }
    }
}