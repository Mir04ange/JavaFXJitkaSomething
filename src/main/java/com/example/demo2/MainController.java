package com.example.demo2;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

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
    private final TextService dialogService = new TextService();
    private final DarekTextService darekTextService = new DarekTextService();
    private Path zalozniSoubor;

    @FXML
    public void initialize() {
        zalozniSoubor = darekTextService.vychoziCesta();
        seznam.setItems(darekService.getDarky());
        hodnoceni.getItems().addAll(1, 2, 3, 4, 5);
        hodnoceni.setValue(1);

        seznam.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> zobrazDetail(newValue));

        if (Files.exists(zalozniSoubor)) {
            nactiZalohu(zalozniSoubor);
        } else {
            ulozZalohu();
        }

        aktualizujStatistiky();
    }

    @FXML
    private void najdiNejhorsi() {
        Darek nej = darekService.najdiNejhorsi();

        if (nej != null) {
            seznam.getSelectionModel().select(nej);
            dialogService.informace(
                    "Nejhorssi darek: " + nej.getNazev()
                            + "\nHodnoceni: " + nej.getHodnoceni() + "/5"
            );
        }
    }

    @FXML
    private void pridejDarek() {
        if (nazev.getText().isBlank()
                || popis.getText().isBlank()
                || hodnoceni.getValue() == null) {
            dialogService.upozorneni("Vypln vsechny uddaje.");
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
        ulozZalohu();
    }

    @FXML
    private void ulozDarky() {
        FileChooser vyberSouboru = new FileChooser();
        vyberSouboru.setTitle("Ulozit sseznam darku");
        vyberSouboru.setInitialFileName("darky.txt");
        vyberSouboru.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Textovy dokument (*.txt)", "*.txt")
        );

        File soubor = vyberSouboru.showSaveDialog(seznam.getScene().getWindow());
        if (soubor == null) {
            return;
        }

        try {
            darekTextService.uloz(soubor.toPath(), darekService.getDarky());
            ulozZalohu();
            dialogService.informace("Seznam darku byl ulozen do:\n" + soubor.getAbsolutePath());
        } catch (IOException e) {
            dialogService.upozorneni("Soubor se nepodarilo ulozit:\n" + e.getMessage());
        }
    }

    @FXML
    private void nactiDarky() {
        FileChooser vyberSouboru = new FileChooser();
        vyberSouboru.setTitle("Nacist sseznam darku");
        vyberSouboru.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Textovy dokument (*.txt)", "*.txt")
        );

        File soubor = vyberSouboru.showOpenDialog(seznam.getScene().getWindow());
        if (soubor == null) {
            return;
        }

        nactiSoubor(soubor.toPath());
    }

    private void nactiZalohu(Path cesta) {
        try {
            darekService.nahrad(darekTextService.nacist(cesta));
        } catch (IOException ignored) {
            ulozZalohu();
        }
    }

    private void nactiSoubor(Path cesta) {
        try {
            darekService.nahrad(darekTextService.nacist(cesta));
            aktualizujStatistiky();
            ulozZalohu();
        } catch (IOException e) {
            dialogService.upozorneni("Soubor se nepodarilo nacist:\n" + e.getMessage());
        }
    }

    private void ulozZalohu() {
        try {
            darekTextService.uloz(zalozniSoubor, darekService.getDarky());
        } catch (IOException ignored) {
            // Automaticke zalozovani bezi bez dialogu.
        }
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
        celkem.setText("Celkem darku: " + statistikyService.pocet(darekService.getDarky()));
        prumer.setText(String.format("Prumer: %.2f",
                statistikyService.prumer(darekService.getDarky())));

        Darek nej = darekService.najdiNejhorsi();
        nejhorsi.setText("Nejhorsi: " + (nej == null ? "-" : nej.getNazev()));
    }
}
