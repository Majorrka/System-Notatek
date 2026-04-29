package cwiczeenia;

import java.util.HashMap;
import java.util.Map;

public class Analizator {
    public static void main(String[] args) {
        String tekst = "fajny tekst";
        tekst = tekst.toUpperCase();

        Map<Character, Integer> licznik = new HashMap<>();

        for (char c : tekst.toCharArray()) {
            if (Character.isLetter(c)) {
                licznik.put(c, licznik.getOrDefault(c, 0) + 1);
            }
        }

        System.out.println("Częstotliwość liter:");
        licznik.forEach((a, b) -> System.out.println(a + ": " + b));
    }
}