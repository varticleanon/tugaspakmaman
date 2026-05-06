package com.example.databas;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SimpanActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simpan);
        DatabaseHelper db = new DatabaseHelper(this);
        EditText nis = findViewById(R.id.etNIS), nama = findViewById(R.id.etNama), nilai = findViewById(R.id.etNilai);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            db.insertData(nis.getText().toString(), nama.getText().toString(), Integer.parseInt(nilai.getText().toString()));
            Toast.makeText(this, "Berhasil!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}