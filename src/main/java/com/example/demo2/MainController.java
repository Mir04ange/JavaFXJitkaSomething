package com.example.demo2;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainController {

    @FXML private Label celkem;
    @FXML private Label prumer;
    @FXML private Label nejhorsi;
    @FXML private Label detail;
    @FXML private ListView<Darek> seznam;
    @FXML private TextField nazev;
    @FXML private TextArea popis;
    @FXML private ComboBox<Integer> hodnoceni;
    @FXML private CheckBox nechteny;

    private final DarekService darekService = new DarekService();
    private final StatistikyService statistikyService = new StatistikyService();
    private final DarekDetailFormatter detailFormatter = new DarekDetailFormatter();
    private final DialogService dialogService = new DialogService();

    @FXML
    public void initialize() {
        seznam.setItems(darekService.getDarky());
        hodnoceni.getItems().addAll(1, 2, 3, 4, 5);
        hodnoceni.setValue(1);

        seznam.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> zobrazDetail(newValue));

        aktualizujStatistiky();
    }

    @FXML
    private void najdiNejhorsi() {
        Darek nej = darekService.najdiNejhorsi();

        if (nej != null) {
            seznam.getSelectionModel().select(nej);
            dialogService.informace(
                    "Nejhorší dárek: " + nej.getNazev()
                            + "\nHodnocení: " + nej.getHodnoceni() + "/5"
            );
        }
    }

    @FXML
    private void pridejDarek() {
        if (nazev.getText().isBlank()
                || popis.getText().isBlank()
                || hodnoceni.getValue() == null) {
            dialogService.upozorneni("Vyplň všechny údaje.");
            return;
        }

        Darek darek = new Darek(
                nazev.getText().trim(),
                popis.getText().trim(),
                hodnoceni.getValue(),
                nechteny.isSelected()
        );

        darekService.pridat(darek);
        seznam.getSelectionModel().select(darek);
        vycistiFormular();
        aktualizujStatistiky();
    }

    private void vycistiFormular() {
        nazev.clear();
        popis.clear();
        hodnoceni.setValue(1);
        nechteny.setSelected(false);
    }

    private void zobrazDetail(Darek darek) {
        detail.setText(detailFormatter.naFormatovani(darek));
    }

    private void aktualizujStatistiky() {
        celkem.setText("Celkem dárků: "
                + statistikyService.pocet(darekService.getDarky()));
        prumer.setText(String.format("Průměr: %.2f",
                statistikyService.prumer(darekService.getDarky())));

        Darek nej = darekService.najdiNejhorsi();
        nejhorsi.setText("Nejhorší: " + (nej == null ? "-" : nej.getNazev()));
    }
}
