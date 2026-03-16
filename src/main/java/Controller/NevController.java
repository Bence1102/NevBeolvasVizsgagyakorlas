package Controller;

import Modell.SajatNev;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NevController {
    private SajatNev modell;

    public void indit() {
        String beolvasottNev = beolvas("fajl.txt");
        if (beolvasottNev == null || beolvasottNev.isBlank()) {
            System.out.println("Hiba: A fájl üres vagy nem található!");
            return;
        }

        this.modell = new SajatNev(beolvasottNev);
        System.out.println("Eredeti: Szente Bence");
        szamolBetuk();
        kiirMonogram();
        csereEsKiir();
        abcBetuRend();
    }
    private String beolvas(String utvonal) {
        try {
            return Files.readString(Paths.get(utvonal)).trim();
        } catch (IOException e) {
            return null;
        }
    }
    private void szamolBetuk() {
            String[] reszek = modell.getTeljesNev().split("\\s+");
            int osszeg = 0;
            for (String resz : reszek) {
                osszeg += resz.length();
            }
            System.out.println("1. Betűk száma: " + osszeg);
    }
    private void kiirMonogram() {
        String[] reszek = modell.getTeljesNev().split(" ");
        if (reszek.length >= 2) {
            String vNev = reszek[0];
            String kNev = reszek[1];
            String vMono = "";
            if (vNev.length() >= 2 && (vNev.toLowerCase().startsWith("sz"))) {
                vMono = vNev.substring(0, 1).toUpperCase() + vNev.substring(1, 2).toLowerCase();
            } else {
                vMono = vNev.substring(0, 1).toUpperCase();
            }
            String kMono = kNev.substring(0, 1).toUpperCase();
            System.out.println("2. Monogram: " + vMono + "." + kMono + ".");
        }
    }
    private void csereEsKiir() {
        String[] reszek = modell.getTeljesNev().split(" ");
        if (reszek.length >= 2) {
            String vNev = reszek[0];
            String kNev = reszek[1];

            if (vNev.length() >= 2 && kNev.length() >= 2) {
                String vEleje = vNev.substring(0, 2);
                String kEleje = kNev.substring(0, 2);
                String vVege = vNev.substring(2);
                String kVege = kNev.substring(2);
                String ujVNev = kEleje + vVege;
                String ujKNev = vEleje + kVege;

                System.out.println("3. Módosított név: " + ujVNev + " " + ujKNev);
            } else {
                System.out.println("3. A nevek túl rövidek a cseréhez!");
            }
        }
    }

    private void abcBetuRend() {
        String nev = modell.getTeljesNev().replace(" ", "").toLowerCase();
        char[] betuk = nev.toCharArray();
        java.util.Arrays.sort(betuk);
        String rendezettBetuk = new String(betuk);
        System.out.println("4. A név betűi ABC sorrendben: " + rendezettBetuk);
    }
}