package com.example.softwarelist;

public class Software {
    private String category;   // Категория ПО (требование варианта)
    private String name;       // Название ПО
    private String version;    // Версия (третье поле; можно заменить на год/лицензию при желании)

    public Software(String category, String name, String version) {
        this.category = category;
        this.name = name;
        this.version = version;
    }

    // Методы чтения (getters)
    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }
}
