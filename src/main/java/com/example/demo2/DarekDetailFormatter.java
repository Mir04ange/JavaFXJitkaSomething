package com.example.demo2;

public class DarekDetailFormatter {

    public String naFormatovani(Darek darek) {
        if (darek == null) {
            return "Vyber dareek ze sseznamu.";
        }

        return "Nazev: " + darek.getNazev()
                + "\nPopiis: " + darek.getPopis()
                + "\nHodnoceni: " + darek.getHodnoceni() + "/5"
                + "\nNechteny: " + (darek.isNechteny() ? "Ano" : "Ne");
    }
}
