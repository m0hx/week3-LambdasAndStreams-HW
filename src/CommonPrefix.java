public class CommonPrefix {

    public static String longestCommonPrefix(String[] words) {
        //  Check if array is empty or null
        if (words == null || words.length == 0) {
            return "";
        }

        // Take the [first word] as starting point
        String firstWord = words[0];

        // Go through each character position in the first word
        for (int i = 0; i < firstWord.length(); i++) {
            // Get the character at position i from the first word
            char letter = firstWord.charAt(i);

            // Check all other words to see if they have the same letter at this position
            for (int j = 1; j < words.length; j++) {
                String currentWord = words[j];

                // Check if this word is too short OR if the letter doesn't match
                if (i >= currentWord.length() || currentWord.charAt(i) != letter) {
                    // Found a mismatch!! Return the prefix up to this point
                    return firstWord.substring(0, i);
                }
            }
        }

        // If we got through all letters, first word is the common prefix
        return firstWord;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
        System.out.println(longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
        System.out.println(longestCommonPrefix(new String[]{"school", "schedule", "scheme"}));
    }
}