package com.example.softwarelist;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private Spinner spCategories;
    private TextView tvResult;
    private Button btnShow;

    // Дополнительный класс (репозиторий), как требует задание
    private final SoftwareRepository repository = new SoftwareRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Привязка виджетов по id, как требует задание (findViewById)
        spCategories = findViewById(R.id.spCategories);
        tvResult = findViewById(R.id.tvResult);
        btnShow = findViewById(R.id.btnShow);

        // Заполняем данные (7 объектов)
        repository.makeList();

        // ArrayAdapter.createFromResource берёт значения из @array/soft_categories
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.soft_categories,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategories.setAdapter(adapter);

        // Обработчик кнопки
        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String category = String.valueOf(spCategories.getSelectedItem());
                String data = repository.getByCategory(category);
                tvResult.setText(data);
            }
        });
    }
}
