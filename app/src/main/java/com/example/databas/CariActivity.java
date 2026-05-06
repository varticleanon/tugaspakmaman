package com.example.databas;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CariActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cari);
        DatabaseHelper db = new DatabaseHelper(this);
        EditText et = findViewById(R.id.etCari);
        TextView tv = findViewById(R.id.tvHasilCari);

        findViewById(R.id.btnCariData).setOnClickListener(v -> {
            Cursor c = db.getOneData(et.getText().toString());
            if(c.moveToFirst()) tv.setText("Nama: " + c.getString(1) + "\nNilai: " + c.getString(2));
            else tv.setText("Data Tidak Ditemukan");
        });
    }
}