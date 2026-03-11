package hu.szamalk;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class EmberProgram {

    public static List<Ember> beolvasEmberek() {
        List<Ember> lista = new ArrayList<>();
        try {
            File file = new File("emberek");
            Scanner sc = new Scanner(file);
            sc.nextLine();
            while (sc.hasNextLine()) {
                String sor = sc.nextLine();
                String[] adat = sor.split(";");
                String nev = adat[0];
                int kor = Integer.parseInt(adat[1]);
                String cim = adat[2];
                lista.add(new Ember(nev, kor, cim));
            }
            sc.close();
        } catch (Exception e) {
            return null;
        }
        return lista;
    }

    public static Ember legidosebb(List<Ember> lista) {
        Ember max = lista.get(0);
        for (Ember e : lista) {
            if (e.getKor() > max.getKor()) {
                max = e;
            }
        }
        return max;
    }

    public static boolean mindenkiElmúlt18(List<Ember> lista) {
        for (Ember e : lista) {
            if (e.getKor() <= 18) {
                return false;
            }
        }
        return true;
    }

    public static Map<String, Integer> lakosokVarosonkent(List<Ember> lista) {
        Map<String, Integer> stat = new HashMap<>();
        for (Ember e : lista) {
            String varos = e.getCim();
            stat.put(varos, stat.getOrDefault(varos, 0) + 1);
        }
        return stat;
    }
}
