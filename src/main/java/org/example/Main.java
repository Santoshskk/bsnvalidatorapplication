package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("BSN checker. Typ een BSN ('q' om te stoppen).");

        //try-with-resources sluit de scanner als ik q doe of stopt
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("Voer BSN in: ");
                if (!sc.hasNextLine()) break;
                String input = sc.nextLine();
                if (input == null) break;

                String s = input.trim();
                if (s.equalsIgnoreCase("q")) break;

                if (BSNValidator.isValid(s)) {
                    System.out.println("GOED: geldig BSN");
                } else {
                    System.out.println("ONGELDIG: probeer opnieuw");
                }
            }
        }

        System.out.println("BSNCHEKKER gestopt.");
    }
}
