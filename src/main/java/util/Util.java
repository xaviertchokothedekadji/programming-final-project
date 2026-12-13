package util;

public class Util {

    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";

        for (String word : words) {
            if (!word.isEmpty()) {
                String formattedWord = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                result += formattedWord + " ";
            }
        }

        if (!result.isEmpty()) {
            result = result.substring(0, result.length() - 1);
        }

        return result;
    }
}
