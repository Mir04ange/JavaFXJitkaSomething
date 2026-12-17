package com.example.demo2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DarekService {

    private final ObservableList<Darek> darky = FXCollections.observableArrayList();

    public DarekService() {
        darky.addAll(
                new Darek("Ponožky", "Nechtěný dárek.", 1, true),
                new Darek("Hrnek", "Hrnek s nepovedeným obrázkem.", 2, true),
                new Darek("Dárková sada", "Sada věcí, které už mám.", 3, false)
        );
    }

    public ObservableList<Darek> getDarky() {
        return darky;
    }

    public void pridat(Darek darek) {
        darky.add(darek);
    }

    public Darek najdiNejhorsi() {
        return darky.stream()
                .min(java.util.Comparator.comparingInt(Darek::getHodnoceni))
                .orElse(null);
    }
}

