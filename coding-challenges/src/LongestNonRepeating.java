void main() {
    printAndEvaluate("dvdf", 3);
    printAndEvaluate("aab", 2);
    printAndEvaluate("abcabcbb", 3);
    printAndEvaluate("bbbbb", 1);
    printAndEvaluate("pwwkew", 3);
    printAndEvaluate("abcdef", 6);
    printAndEvaluate("abba", 2);
    printAndEvaluate("", 0);
    printAndEvaluate("a", 1);
    printAndEvaluate("aa", 1);
}

public static void printAndEvaluate(final String input, final int expected) {
    final int actual = longestUniqueSubstring(input);

    System.out.println(
            "\"" + input + "\" -> " + actual +
                    " | Expected: " + expected +
                    " | " + (actual == expected ? "PASS" : "FAIL")
    );
}

private static int longestUniqueSubstring(final String input) {
    if (input.length() <=1){
        return input.length();
    }

    HashSet<Character> map = new HashSet<>();
    int maxUnique = 0;
    int counter = 0;

    for(char letter:input.toCharArray()){
        if(!map.contains(letter)){
            counter++;
            maxUnique = Math.max(maxUnique,counter);
            map.add(letter);
        }else{
            counter = 1;
            map.clear();
            map.add(letter);
        }
    }
    return maxUnique;
}
