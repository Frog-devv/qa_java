package com.example;

import java.util.List;

public class Lion {

    private final Predator predator;
    private final boolean hasMane;
    private final int kittensCount; // Храним количество котят прямо здесь


    public Lion(String sex, Predator predator, int kittensCount) throws Exception {
        this.predator = predator;
        this.kittensCount = kittensCount;

        if ("Самец".equals(sex)) {
            hasMane = true;
        } else if ("Самка".equals(sex)) {
            hasMane = false;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самец или самка");
        }
    }

    public int getKittens() {
        return kittensCount;
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return predator.eatMeat();
    }
}