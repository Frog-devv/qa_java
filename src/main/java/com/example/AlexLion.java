package com.example;

import java.util.List;

public class AlexLion extends Lion {

    // Всегда передаем "Самец" и 0 котят в конструктор родителя
    public AlexLion(Predator predator) throws Exception {
        super("Самец", predator, 0);
    }

    @Override
    public int getKittens() {
        return 0;
    }

    public List<String> getFriends() {
        return List.of("Марти", "Глория", "Мелман");
    }

    public String getPlaceOfLiving() {
        return "Нью-Йоркский зоопарк";
    }
}