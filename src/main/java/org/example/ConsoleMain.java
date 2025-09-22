package org.example;

import java.util.Scanner;
import java.util.logging.Logger;


public class ConsoleMain {
    private static final Logger LOG = Logger.getLogger(ConsoleMain.class.getName());

    public static void main(String[] args) {
        LOG.info("BSN checker. Typ een BSN ('q' om te stoppen).");

        // try-with-resources sluit de scanner netjes af
        try (Scanner sc = new Scanner(System.in)) {
            while (sc.hasNextLine()) {
                LOG.info("Voer BSN in:");
                String s = sc.nextLine().trim();

                if ("q".equalsIgnoreCase(s)) {
                    break;
                }

                if (BSNValidator.isValid(s)) {
                    LOG.info("GOED: geldig BSN");
                } else {
                    LOG.info("ONGELDIG: probeer opnieuw");
                }
            }
        }

        LOG.info("BSNCHEKKER gestopt.");
    }
}
