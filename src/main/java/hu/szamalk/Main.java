package hu.szamalk;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        String[] nevek = NevekProgram.beolvas();
        if (nevek == null) {
            System.out.println("Hiba történt a fájl beolvasásakor.");
            return;
        }

        System.out.println("Összes név: " + nevek.length);
        NevekProgram.kiirMindenNev();

        List<Ember> emberek = EmberProgram.beolvasEmberek();
        if (emberek == null) {
            System.out.println("Hiba a fájl beolvasásakor.");
            return;
        }

        Ember legidosebb = EmberProgram.legidosebb(emberek);
        System.out.println("A legidősebb ember: " + legidosebb.getNev());

        boolean mind18 = EmberProgram.mindenkiElmúlt18(emberek);
        if (mind18) {
            System.out.println("Mindenki elmúlt 18 éves.");
        } else {
            System.out.println("Nem mindenki múlt el 18 éves.");
        }

        Map<String, Integer> stat = EmberProgram.lakosokVarosonkent(emberek);
        System.out.println("Hol mennyien laknak:");
        for (String varos : stat.keySet()) {
            System.out.println(varos + ": " + stat.get(varos) + " fő");
        }
    }
}
