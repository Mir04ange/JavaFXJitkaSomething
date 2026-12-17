package com.example.demo2;



import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Comparator;

public class Main extends Application {

    private final ObservableList<Darek> darky =
            FXCollections.observableArrayList();

    private final ListView<Darek> seznam = new ListView<>(darky);

    private final Label detail = new Label("Vyber dárek ze seznamu.");

    private final Label celkem = new Label();
    private final Label prumer = new Label();
    private final Label nejhorsi = new Label();

    @Override
    public void start(Stage stage) {

        darky.addAll(
                new Darek("Ponožky", "Nechtěný dárek.", 1, true),
                new Darek("Hrnek", "Hrnek s nepovedeným obrázkem.", 2, true),
                new Darek("Dárková sada", "Sada věcí, které už mám.", 3, false)
        );

        seznam.setPrefHeight(250);

        seznam.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldValue, newValue) ->
                        zobrazDetail(newValue));

        VBox levy = new VBox(
                10,
                new Label("Seznam dárků"),
                seznam,
                tlacitkoNejhorsi()
        );

        levy.setPadding(new Insets(15));

        VBox pravy = new VBox(
                10,
                new Label("Detail dárku"),
                detail,
                new Separator(),
                new Label("Přidat dárek"),
                formular()
        );

        pravy.setPadding(new Insets(15));
        detail.setWrapText(true);

        HBox statistiky = new HBox(
                25,
                celkem,
                prumer,
                nejhorsi
        );

        statistiky.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setTop(statistiky);
        root.setCenter(new HBox(10, levy, pravy));

        aktualizujStatistiky();

        stage.setTitle("Seznam nejhorších dárků");
        stage.setScene(new Scene(root, 800, 550));
        stage.show();
    }

    private Button tlacitkoNejhorsi() {

        Button button = new Button("Nejhorší dárek");

        button.setOnAction(e -> {

            Darek nej = darky.stream()
                    .min(Comparator.comparingInt(Darek::getHodnoceni))
                    .orElse(null);

            if (nej != null) {

                seznam.getSelectionModel().select(nej);

                new Alert(
                        Alert.AlertType.INFORMATION,
                        "Nejhorší dárek: " + nej.getNazev()
                                + "\nHodnocení: "
                                + nej.getHodnoceni() + "/5"
                ).showAndWait();
            }
        });

        return button;
    }

    private VBox formular() {

        TextField nazev = new TextField();
        nazev.setPromptText("Název");

        TextArea popis = new TextArea();
        popis.setPromptText("Popis");
        popis.setPrefRowCount(3);

        ComboBox<Integer> hodnoceni = new ComboBox<>();
        hodnoceni.getItems().addAll(1, 2, 3, 4, 5);
        hodnoceni.setValue(1);

        CheckBox nechteny = new CheckBox("Nechtěný dárek");

        Button pridat = new Button("Přidat dárek");

        pridat.setOnAction(e -> {

            if (nazev.getText().isBlank()
                    || popis.getText().isBlank()
                    || hodnoceni.getValue() == null) {

                new Alert(
                        Alert.AlertType.WARNING,
                        "Vyplň všechny údaje."
                ).showAndWait();

                return;
            }

            Darek darek = new Darek(
                    nazev.getText().trim(),
                    popis.getText().trim(),
                    hodnoceni.getValue(),
                    nechteny.isSelected()
            );

            darky.add(darek);

            seznam.getSelectionModel().select(darek);

            nazev.clear();
            popis.clear();
            hodnoceni.setValue(1);
            nechteny.setSelected(false);

            aktualizujStatistiky();
        });

        return new VBox(
                8,
                new Label("Název"),
                nazev,
                new Label("Popis"),
                popis,
                new Label("Hodnocení 1–5"),
                hodnoceni,
                nechteny,
                pridat
        );
    }

    private void zobrazDetail(Darek darek) {

        if (darek == null) {
            detail.setText("Vyber dárek ze seznamu.");
            return;
        }

        detail.setText(
                "Název: " + darek.getNazev()
                        + "\nPopis: " + darek.getPopis()
                        + "\nHodnocení: " + darek.getHodnoceni() + "/5"
                        + "\nNechtěný: "
                        + (darek.isNechteny() ? "Ano" : "Ne")
        );
    }

    private void aktualizujStatistiky() {

        celkem.setText("Celkem dárků: " + darky.size());

        double prumerne = darky.stream()
                .mapToInt(Darek::getHodnoceni)
                .average()
                .orElse(0);

        prumer.setText(String.format("Průměr: %.2f", prumerne));

        Darek nej = darky.stream()
                .min(Comparator.comparingInt(Darek::getHodnoceni))
                .orElse(null);

        nejhorsi.setText(
                "Nejhorší: " + (nej == null ? "-" : nej.getNazev())
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}

