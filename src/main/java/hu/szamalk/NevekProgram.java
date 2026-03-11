package hu.szamalk;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NevekProgram {

    public static String[] beolvas() {
        try {
            File file = new File("nevek");
            Scanner fileScanner = new Scanner(file);

            String sor = fileScanner.nextLine();
            fileScanner.close();

            // Nevek tömbbé alakítása
            return sor.split(",");

        } catch (FileNotFoundException e) {
            System.out.println("A fájl nem található.");
            return null;
        }
    }
    public static void kiirMindenNev() {
        String[] nevek = beolvas();

        if (nevek == null) {
            System.out.println("Hiba történt a fájl beolvasásakor.");
            return;
        }

        System.out.println("Összes név listája:");
        for (String nev : nevek) {
            System.out.println(nev.trim());
        }
    }

}
