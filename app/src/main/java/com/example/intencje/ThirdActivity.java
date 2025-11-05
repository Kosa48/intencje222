package com.example.intencje;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {

    private Button btnLocateStart, btnLocateStop;
    private TextView txtLatitude, txtLongitude;
    private LocationManager locationManager;
    private LocationListener locationWatcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        btnLocateStart = findViewById(R.id.btnStart);
        btnLocateStop = findViewById(R.id.btnStop);
        txtLatitude = findViewById(R.id.tvSzer);
        txtLongitude = findViewById(R.id.tvDlug);

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        locationWatcher = new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                String latitudeValue = String.valueOf(location.getLatitude());
                String longitudeValue = String.valueOf(location.getLongitude());
                txtLatitude.setText("Szerokość: " + latitudeValue);
                txtLongitude.setText("Długość: " + longitudeValue);
            }
        };

        btnLocateStart.setOnClickListener(v -> {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED &&
                    ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                            != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
                return;
            }
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 2000, 1, locationWatcher);
            btnLocateStart.setEnabled(false);
            btnLocateStop.setEnabled(true);
        });

        btnLocateStop.setOnClickListener(v -> {
            locationManager.removeUpdates(locationWatcher);
            btnLocateStart.setEnabled(true);
            btnLocateStop.setEnabled(false);
        });

        btnLocateStop.setEnabled(false);
    }
}
