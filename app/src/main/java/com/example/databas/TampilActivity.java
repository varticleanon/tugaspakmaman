package com.example.databas;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TampilActivity extends AppCompatActivity {
    DatabaseHelper db;
    ListView lv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tampil);

        db = new DatabaseHelper(this);
        lv = findViewById(R.id.lv_data);

        Cursor cursor = db.getAllData();

        // Sesuaikan nama kolom database
        String[] from = new String[]{"NIS", "NAMA", "NILAI"};
        int[] to = new int[]{R.id.tv_nis, R.id.tv_nama, R.id.tv_nilai};

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, R.layout.list_item, cursor, from, to, 0);

        // Binding data agar muncul format "nis = ", "nama = ", dsb.
        adapter.setViewBinder((view, dataCursor, columnIndex) -> {
            String val = dataCursor.getString(columnIndex);
            if (view.getId() == R.id.tv_nis) {
                ((TextView) view).setText("Nis = " + val);
                return true;
            } else if (view.getId() == R.id.tv_nama) {
                ((TextView) view).setText("Nama = " + val);
                return true;
            } else if (view.getId() == R.id.tv_nilai) {
                ((TextView) view).setText("Nilai = " + val);
                return true;
            }
            return false;
        });

        lv.setAdapter(adapter);
    }
}