void main() {
    printAndEvaluate(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}); // 9
    printAndEvaluate(new int[]{9, 9, 9, 8, 7, 5, 4, 3, 3, 3, 2, 1, 0, -2, -1, 11, -4}); // 8
    printAndEvaluate(new int[]{1});
    printAndEvaluate(new int[]{});
}

public static void printAndEvaluate(int[] input) {
    System.out.println((Arrays.toString(Arrays.stream(input).toArray())) + " " + findConsecutive(input));
}

private static int findConsecutive(final int[] input) {
    if (input.length <= 1) {
        return input.length;
    }

    ArrayList<Integer> list = new ArrayList<>();
    for (int i = 0; i < input.length; i++) {
        list.add(input[i]);
    }

    list.sort((a, b) -> a.compareTo(b));

    int maxConsecutive = 1;
    int runningConsecutive = 1;
    int workingNum = list.get(0);
    for (int i = 1; i < list.size(); i++) {
        if (list.get(i) - 1L == workingNum) {
            runningConsecutive++;
            if(maxConsecutive<runningConsecutive){
                maxConsecutive = runningConsecutive;
            }
        } else if (list.get(i) != workingNum) {
            runningConsecutive = 1;
        }
        workingNum = list.get(i);
    }
    return maxConsecutive;
}