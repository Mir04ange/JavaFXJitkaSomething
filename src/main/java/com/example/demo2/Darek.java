package com.example.demo2;



package cz.darky;

public class Darek {
    private final String nazev;
    private final String popis;
    private final int hodnoceni;
    private final boolean nechteny;

    public Darek(String nazev, String popis, int hodnoceni, boolean nechteny) {
        this.nazev = nazev;
        this.popis = popis;
        this.hodnoceni = hodnoceni;
        this.nechteny = nechteny;
    }

    public String getNazev() {
        return nazev;
    }

    public String getPopis() {
        return popis;
    }

    public int getHodnoceni() {
        return hodnoceni;
    }

    public boolean isNechteny() {
        return nechteny;
    }

    @Override
    public String toString() {
        return nazev + " (" + hodnoceni + "/5)";
    }
}

