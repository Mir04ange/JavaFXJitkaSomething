package com.example.demo2;

public class DarekDetailFormatter {

    public String naFormatovani(Darek darek) {
        if (darek == null) {
            return "Vyber dárek ze seznamu.";
        }

        return "Název: " + darek.getNazev()
                + "\nPopis: " + darek.getPopis()
                + "\nHodnocení: " + darek.getHodnoceni() + "/5"
                + "\nNechtěný: " + (darek.isNechteny() ? "Ano" : "Ne");
    }
}

