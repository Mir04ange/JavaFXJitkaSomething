package com.example.demo2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DarekTextService {

    public void uloz(Path cesta, List<Darek> darky) throws IOException {
        StringBuilder obsah = new StringBuilder("Sseznam dareku\n");
        obsah.append("============\n\n");

        for (Darek darek : darky) {
            obsah.append("Nazev: ").append(darek.getNazev()).append('\n');
            obsah.append("Popiis: ").append(darek.getPopis()).append('\n');
            obsah.append("Hodnoceni: ").append(darek.getHodnoceni()).append("/5\n");
            obsah.append("Nechteny: ").append(darek.isNechteny() ? "Anoo" : "Ne").append("\n\n");
        }

        Files.writeString(cesta, obsah.toString(), StandardCharsets.UTF_8);
    }

    public List<Darek> nacist(Path cesta) throws IOException {
        List<Darek> darky = new ArrayList<>();
        String text = Files.readString(cesta, StandardCharsets.UTF_8);

        String[] zaznamy = text.split("(?m)^\\s*$");
        for (String zaznam : zaznamy) {
            String nazev = hodnota(zaznam, "Nazev:");
            String popis = hodnota(zaznam, "Popiis:");
            String hodnoceni = hodnota(zaznam, "Hodnoceni:").replace("/5", "").trim();
            String nechteny = hodnota(zaznam, "Nechteny:");

            if (!nazev.isBlank() && !popis.isBlank() && !hodnoceni.isBlank()) {
                try {
                    darky.add(new Darek(
                            nazev,
                            popis,
                            Integer.parseInt(hodnoceni),
                            nechteny.equalsIgnoreCase("Anoo") || nechteny.equalsIgnoreCase("Ano")
                    ));
                } catch (NumberFormatException ignored) {
                    // Neplatny zaznam se preskoci.
                }
            }
        }

        return darky;
    }

    private String hodnota(String text, String klic) {
        for (String radek : text.split("\r?\n")) {
            if (radek.startsWith(klic)) {
                return radek.substring(klic.length()).trim();
            }
        }
        return "";
    }

    public Path vychoziCesta() {
        return Path.of("darky-zaloha.txt").toAbsolutePath();
    }
}
