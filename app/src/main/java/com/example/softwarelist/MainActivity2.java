package com.example.softwarelist;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    private TextView tvDetails;
    private final SoftwareRepository repository = new SoftwareRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        tvDetails = findViewById(R.id.tvDetails);

        // Получаем категорию из явного интента
        String category = getIntent() != null && getIntent().getExtras() != null
                ? getIntent().getExtras().getString("category", "")
                : "";

        repository.makeList();
        String data = "Категория: " + category + "\n" + repository.getByCategory(category);
        tvDetails.setText(data);
    }
}
