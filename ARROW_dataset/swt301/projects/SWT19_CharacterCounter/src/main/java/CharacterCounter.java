import java.util.HashMap;

public class CharacterCounter {
    public static HashMap<String, Integer> countCharacters(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }
        int upperCaseCount = 0;
        int lowerCaseCount = 0;
        int numericCount = 0;
        int specialCharCount = 0;
        for (char c: input.toCharArray()) {
            if (Character.isUpperCase(c)) {
                upperCaseCount++;
            } else if (Character.isLowerCase(c)) {
                lowerCaseCount++;
            } else if (Character.isDigit(c)) {
                numericCount++;
            } else {
                specialCharCount++;
            }
        }
        HashMap<String, Integer> characterCounts = new HashMap<>();
        characterCounts.put("UpperCase", upperCaseCount);
        characterCounts.put("LowerCase", lowerCaseCount);
        characterCounts.put("Numeric", numericCount);
        characterCounts.put("SpecialCharacter", specialCharCount);
        return characterCounts;
    }
}
