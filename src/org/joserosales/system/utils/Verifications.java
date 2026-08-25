/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joserosales.system.utils;

/**
 *
 * @author informatica
 */
public class Verifications {

    public Verifications() {
    }

    public Boolean equalsText(String textOriginal, String textCompare) {
        return textOriginal.equals(textCompare);
    }

    public Boolean emptyText(String text) {
        boolean isEmpty = false;

        if (text.isEmpty() && text.isBlank()) {
            isEmpty = true;
        }
        return isEmpty;
    }

    public Boolean validateLengthText(String text, int lengthMax) {
        return text.length() <= lengthMax;
    }

    public Boolean validateEmail(String email) {
        return true;
    }

}
