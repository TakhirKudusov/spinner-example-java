package com.example.softwarelist;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Info extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        TextView tv = findViewById(R.id.tvInfo);

        // Получаем неявный Intent и проверяем action
        Intent intent = getIntent();
        String action = intent != null ? intent.getAction() : null;

        String format;
        String textInfo;
        if ("ru.intent.action.showtime".equals(action)) {
            format = "HH:mm:ss";
            textInfo = "Время: ";
        } else { // по умолчанию или ru.intent.action.showdate
            format = "dd.MM.yyyy";
            textInfo = "Дата: ";
        }

        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.getDefault());
        String datetime = sdf.format(new Date(System.currentTimeMillis()));
        tv.setText(textInfo + datetime);
    }
}
