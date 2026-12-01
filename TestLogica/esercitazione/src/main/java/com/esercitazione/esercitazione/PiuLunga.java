package com.esercitazione.esercitazione;

public class PiuLunga {

    public static void main(String[] args) {

        String[] nomi = {"Anna", "Marco", "Alice", "Luca", "Andrea"};

        String risultato = trovaPiuLunga(nomi);

        System.out.println(risultato);
    }

    public static String trovaPiuLunga(String[] nomi) {

        String piuLunga = nomi[0];

        for (int i = 1; i < nomi.length; i++) {

            if (nomi[i].length() > piuLunga.length()) {
                piuLunga = nomi[i];
            }
        }

        return piuLunga;
    }
}