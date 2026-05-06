package com.example.databas;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.cardMenuSimpan).setOnClickListener(v -> startActivity(new Intent(this, SimpanActivity.class)));
        findViewById(R.id.cardMenuTampil).setOnClickListener(v -> startActivity(new Intent(this, TampilActivity.class)));
        findViewById(R.id.cardMenuCari).setOnClickListener(v -> startActivity(new Intent(this, CariActivity.class)));
        findViewById(R.id.cardMenuEdit).setOnClickListener(v -> startActivity(new Intent(this, EditActivity.class)));
        findViewById(R.id.cardMenuHapus).setOnClickListener(v -> startActivity(new Intent(this, HapusActivity.class)));
        findViewById(R.id.btnKeluar).setOnClickListener(v -> finish());
    }
}