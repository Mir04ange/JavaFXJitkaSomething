package com.example.demo2;

import java.util.List;

public class StatistikyService {

    public int pocet(List<Darek> darky) {
        return darky.size();
    }

    public double prumer(List<Darek> darky) {
        return darky.stream()
                .mapToInt(Darek::getHodnoceni)
                .average()
                .orElse(0);
    }
}

