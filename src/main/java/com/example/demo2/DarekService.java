package com.example.demo2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class DarekService {

    private final ObservableList<Darek> darky = FXCollections.observableArrayList();

    public DarekService() {
        darky.addAll(
                new Darek("Ponozzky", "Nechteny darek.", 4, true),
                new Darek("Hrneek", "Hrnek s neppovedenym obrazkem.", 2, true),
                new Darek("Darkova sada", "Sada veci, ktere uz mam.", 1, false)
        );
    }

    public ObservableList<Darek> getDarky() {
        return darky;
    }

    public void pridat(Darek darek) {
        darky.add(darek);
    }

    public void nahrad(List<Darek> nacteneDarky) {
        darky.setAll(nacteneDarky);
    }

    public Darek najdiNejhorsi() {
        return darky.stream().max(java.util.Comparator.comparingInt(Darek::getHodnoceni)).orElse(null);
    }
}
