package com.example.intencje;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnOpenWeb, btnShowLocation;
    private EditText inputAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return windowInsets;
        });

        btnOpenWeb = findViewById(R.id.btnSecond);
        btnShowLocation = findViewById(R.id.btnThird);
        inputAddress = findViewById(R.id.editUrl);

        btnOpenWeb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String websiteUrl = inputAddress.getText().toString().trim();
                Intent openPageIntent = new Intent( MainActivity .this, SecondActivity.class);
                openPageIntent.putExtra("link", websiteUrl);
                startActivity(openPageIntent);
            }
        });

        btnShowLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent locationIntent = new Intent( MainActivity .this, ThirdActivity.class);
                startActivity(locationIntent);
            }
        });
    }
}
