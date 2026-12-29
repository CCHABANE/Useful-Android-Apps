package com.example.myapplication;
import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
//import java.time.*;//* calls all classes that will be used ,in time package
public class MainActivity extends AppCompatActivity {
    private final String API_KEY = "98a7aac1831564700c5997b09f36f685";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView txtBrent = findViewById(R.id.brentValue);
        TextView txtWti = findViewById(R.id.WTIValue);
        TextView txtDubai = findViewById(R.id.Dubai);
        TextView txtOPEC = findViewById(R.id.OPEC);
        TextView txtNaturalGas = findViewById(R.id.NaturalGas);
        TextView txtLNG = findViewById(R.id.LNG);
        TextView txtPropane = findViewById(R.id.Propane);
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);

        String hour2 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
        TextView currenttime = findViewById(R.id.lastref);

        currenttime.setText(hour2);
        //LocalTime currentTime = LocalTime.now();
        //String currentHour = currentTime.getHour();F
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.stlouisfed.org/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        FredApiService service = retrofit.create(FredApiService.class);
        fetchPrice(service, "DCOILBRENTEU", txtBrent);
        fetchPrice(service, "DCOILWTICO", txtWti);
        fetchPrice(service, "DHHNGSP", txtNaturalGas);
        fetchPrice(service, "DPROPANEMBTX", txtPropane);
        fetchPrice(service, "POILBREUSDM", txtDubai);
        fetchPrice(service, "GASREGW", txtOPEC);
        fetchPrice(service, "PNGASJPUSDM", txtLNG);
    }
    private void fetchPrice(FredApiService service, String seriesId, TextView textView) {
        Call<FredResponse> call = service.getCommodityPrices(seriesId, API_KEY, "json");

        call.enqueue(new Callback<FredResponse>() {
            @Override
            public void onResponse(Call<FredResponse> call, Response<FredResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<FredResponse.Observation> list = response.body().getObservations();

                    if (list != null && !list.isEmpty()) {
                        // جلب آخر سعر من القائمة
                        String latestPrice = list.get(list.size() - 1).getValue();
                        textView.setText(Math.round(Double.parseDouble(latestPrice) * 100.0) / 100.0 + " $");
                    } else {
                        textView.setText("No inf");
                    }
                } else {
                    textView.setText("E : "+response.code());
                }
            }
            @Override
            public void onFailure(Call<FredResponse> call, Throwable t) {
                textView.setText("Connect");
            }
        });
    }
}