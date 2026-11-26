void main() {
    printAndEvaluate(new int[]{1, 2, 3, 4, 11, 12});
    printAndEvaluate(new int[]{1});
    printAndEvaluate(new int[]{1, 2});
    printAndEvaluate(new int[]{1, 2, 3, 3});
    printAndEvaluate(new int[]{1, 1, 1, 1, 1});
}

public static void printAndEvaluate(int[] input) {
    System.out.println(Arrays.toString(Arrays.stream(input).toArray()) + " " + Arrays.toString(rateLimit(input)));
}

private static boolean[] rateLimit(final int[] input) {
    boolean[] accepted = new boolean[input.length];

    if (input.length == 0) {
        return new boolean[]{};
    }

    ArrayList<Integer> bucket = new ArrayList<>(3);

    for (int i = 0; i < input.length; i++) {
        final int currentTime = input[i];
        final int nineSecAgo = Math.max(currentTime - 9, 0);

        bucket.removeIf(time -> time < nineSecAgo);
        if (bucket.size() < 3) {
            bucket.add(input[i]);
            accepted[i] = true;
        } else {
            accepted[i] = false;
        }
    }
    return accepted;
}