package org.joserosales.system.utils;

public class Validations {

    public Validations() {
    }

    public Boolean equalsText(String textOriginal, String textCompare) {
        return textOriginal.equals(textCompare);
    }

    public Boolean emptyText(String text) {
        boolean isEmpty = false;

        if (text.isEmpty() || text.isBlank()) {
            isEmpty = true;
        }
        return isEmpty;
    }

    public Boolean validateLengthText(String text, int lengthMax) {
        return text.length() <= lengthMax;
    }

    public static Boolean validateEmail(String email) {
        int dotCount = 0, arrobeCount = 0;
        //REGEX . regular expression
        //Valida la existencia de puntos consecutivos
        for (int index = 0; index < email.length(); index++) {
            if (email.charAt(index) == '.') {
                dotCount++;
                if (dotCount > 1) {
                    return false;
                }
            }
        }
        //Valida la existencia de solo un unico arroba
        for (int index = 0; index < email.length(); index++) {
            if (email.charAt(index) == '@') {
                arrobeCount++;
            }
        }
        if (arrobeCount != 1) {
            return false;
        }
        return true;
    }

}
