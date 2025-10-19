package com.example.softwarelist;

import java.util.ArrayList;
import java.util.List;

public class SoftwareRepository {

    private final List<Software> items = new ArrayList<>();

    /**
     * Заполняем список РОВНО 7 объектами ПО.
     * Категории согласованы со Spinner (@array/soft_categories).
     */
    public void makeList() {
        items.clear();
        items.add(new Software("Антивирус", "Kaspersky", "21.16"));
        items.add(new Software("Браузер", "Mozilla Firefox", "129.0"));
        items.add(new Software("IDE", "Android Studio", "2024.x"));
        items.add(new Software("Офис", "LibreOffice", "24.2"));
        items.add(new Software("Графика", "GIMP", "2.10.38"));
        items.add(new Software("Архиватор", "7-Zip", "24.07"));
        items.add(new Software("Медиа", "VLC Media Player", "3.0.21"));
    }

    /**
     * Вернуть данные ПО выбранной категории в виде многострочной строки,
     * как требует задание (строка с отфильтрованными данными).
     */
    public String getByCategory(String category) {
        StringBuilder sb = new StringBuilder();
        for (Software s : items) {
            if (s.getCategory().equals(category)) {
                sb.append("• ")
                        .append(s.getName())
                        .append(" (версия: ")
                        .append(s.getVersion())
                        .append(")\n");
            }
        }
        // Если по категории нет элементов (в этом примере по 1 в каждой категории), покажем заглушку:
        if (sb.length() == 0) {
            sb.append("Нет данных для категории: ").append(category);
        }
        return sb.toString();
    }
}
