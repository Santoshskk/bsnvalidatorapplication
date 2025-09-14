package org.example;

public class BSNValidator {

    //nu kan er geen new gemaakt worden
    private BSNValidator() {
    }
    public static boolean isValid(String input) {
        if (input == null) {
            return false;
        }

        // regex om alles behalven cijfers weg te ha len
        String digits = input.replaceAll("\\D", "");
        if (digits.isEmpty()) {
            return false;
        }

        // als reeks 8 is doe 0 ervoor anders alleen  9
        if (digits.length() == 8) {
            digits = "0" + digits;
        } else if (digits.length() != 9) {
            return false;
        }

        // als alles 0 is
        if ("000000000".equals(digits)) {
            return false;
        }

        // elfproef
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            int d = digits.charAt(i) - '0';
            //9-0 8-1 7-2 6-3 5-4 4-5 3-6 2-7 -1-8
            int weight = (i < 8) ? (9 - i) : -1;
            sum += d * weight;
        }

        return sum % 11 == 0;
    }
}
