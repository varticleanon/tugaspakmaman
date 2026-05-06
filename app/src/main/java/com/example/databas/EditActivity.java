package com.example.databas;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);
        DatabaseHelper db = new DatabaseHelper(this);
        EditText nis = findViewById(R.id.etEditNIS), nama = findViewById(R.id.etNewNama), nilai = findViewById(R.id.etNewNilai);

        findViewById(R.id.btnUpdate).setOnClickListener(v -> {
            db.updateData(nis.getText().toString(), nama.getText().toString(), Integer.parseInt(nilai.getText().toString()));
            Toast.makeText(this, "Terupdate!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}