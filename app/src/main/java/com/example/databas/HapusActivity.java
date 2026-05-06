package com.example.databas;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HapusActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hapus);
        DatabaseHelper db = new DatabaseHelper(this);
        EditText nis = findViewById(R.id.etHapusNIS);

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            db.deleteData(nis.getText().toString());
            Toast.makeText(this, "Terhapus!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}