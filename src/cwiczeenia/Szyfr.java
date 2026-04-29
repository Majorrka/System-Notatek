package cwiczeenia;

import java.util.Scanner;

public class Szyfr {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wpisz tekst: ");
        String input = scanner.nextLine();
        System.out.print("Przesunięcie: ");
        int shift = scanner.nextInt();

        StringBuilder wynik = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base + shift) % 26 + base);
            }
            wynik.append(c);
        }

        System.out.println("Zaszyfrowany tekst: " + wynik);
    }
}
