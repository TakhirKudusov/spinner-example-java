package com.example.softwarelist;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private Spinner spCategories;
    private TextView tvResult;
    private Button btnShow, btnDetails, btnInfo;

    private final SoftwareRepository repository = new SoftwareRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spCategories = findViewById(R.id.spCategories);
        tvResult = findViewById(R.id.tvResult);
        btnShow = findViewById(R.id.btnShow);
        btnDetails = findViewById(R.id.btnDetails);
        btnInfo = findViewById(R.id.btnInfo);

        // Данные из репозитория
        repository.makeList();

        // Адаптер для Spinner из ресурсов (7 категорий)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.soft_categories,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategories.setAdapter(adapter);

        // Старая логика: вывести строку по выбранной категории в текущем экране
        btnShow.setOnClickListener(v -> {
            String category = String.valueOf(spCategories.getSelectedItem());
            String data = repository.getByCategory(category);
            tvResult.setText(data);
        });

        // Новая логика ЛР 7_1: явный интент -> MainActivity2 (категория в extra)
        btnDetails.setOnClickListener(v -> {
            String category = String.valueOf(spCategories.getSelectedItem());
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("category", category);
            startActivity(intent);
        });

        // Новая логика ЛР 7_1: неявный интент -> Info (дата/время)
        btnInfo.setOnClickListener(v -> {
            // В примере задания вызывают "ru.intent.action.showdate" (или "showtime")
            // Сделаем запуск по "showdate"
            Intent intent = new Intent("ru.intent.action.showdate");
            startActivity(intent);
        });
    }
}
