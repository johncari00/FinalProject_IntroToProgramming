package org.example;

/**
 * Class of Utility
 * @author John Carlo Fabro
 */
public class Util {

    /**
     * Converts each word in a string to title case.
     * Words are separated by a space
     * @param str the given string
     * @return the string in titlecase
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.split(" ", -1);    // -1 keeps extra spaces
        String result = "";
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (!word.isEmpty()) {
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }
}
