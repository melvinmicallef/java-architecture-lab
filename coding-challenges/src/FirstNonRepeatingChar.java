void main() {
    printAndEvaluate("testing");
    printAndEvaluate("");
    printAndEvaluate("a");
    printAndEvaluate("rewqwery");
    printAndEvaluate("abcdesfrf");
    printAndEvaluate("sssssss");
    printAndEvaluate("aabb");
}

public static void printAndEvaluate(String input) {
//    System.out.println(input + " " + firstUniqueCharacter(input));
    System.out.println(input + " " + firstUniqueCharacterHashMap(input));
}

private static int firstUniqueCharacterHashMap(final String input) {
    if (input.isEmpty()) {
        return -1;
    }
    if (input.length() == 1) {
        return 0;
    }

    HashMap<Character,Integer> map = new HashMap<>();

    for (int i = 0; i < input.length(); i++) {
        map.putIfAbsent(input.charAt(i),i);
    }

    for (int i = 0; i < input.length(); i++) {
        final Integer place = map.get(input.charAt(i));
        if(place == null || place == i){
            return i;
        }
    }

    return -1;
}

// return original 0 based index, -1 if every char repeats, -1 for empty strings
public static int firstUniqueCharacter(final String input) {
    final int stringLength = input.length();
    if (stringLength == 0) {
        return -1;
    }
    if (stringLength == 1) {
        return 0;
    }

    for (int firstCharIndex = 0; firstCharIndex < stringLength; firstCharIndex++) {
        boolean found = false;
        for (int secondCharIndex = 0; secondCharIndex < stringLength; secondCharIndex++) {
            if(secondCharIndex == firstCharIndex){
                continue;
            }
            if (input.charAt(firstCharIndex) == input.charAt(secondCharIndex)) {
                found = true;
                break;
            }
        }
        if (!found) {
            return firstCharIndex;

        }
    }
    return -1;
}