
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LongestStablePeriod {

    public static void main(String[] args) {
        printAndEvaluate(new int[]{8, 2, 4, 7}, 4); // Expected: 2
        printAndEvaluate(new int[]{10, 1, 2, 4, 7, 2}, 5); // Expected: 4
        printAndEvaluate(new int[]{4, 4, 4, 4}, 0); // Expected: 4
        printAndEvaluate(new int[]{1, 2, 3, 4, 5}, 2); // Expected: 3
        printAndEvaluate(new int[]{10, 1, 10, 1}, 0); // Expected: 1
        printAndEvaluate(new int[]{5}, 3); // Expected: 1
        printAndEvaluate(new int[]{}, 5); // Expected: 0
        printAndEvaluate(new int[]{8, 3, 6, 4, 5}, 3); // Expected: 4
        printAndEvaluate(new int[]{1, 100, 1, 100}, 99); // Expected: 4
        printAndEvaluate(new int[]{100, 0, 100}, 0); // Expected: 1
    }

    public static void printAndEvaluate(final int[] input, final int threshold) {
        System.out.println(
                Arrays.toString(input) +
                        " | Threshold: " + threshold +
                        " -> " + longestStablePeriod(input, threshold)
        );
    }

    private static int longestStablePeriod(final int[] usage, final int threshold) {
        if (usage.length < 2) {
            return usage.length;
        }

        final Deque<Integer> queue = new ArrayDeque<>();
        queue.push(usage[0]);

        int maxStable = 1;
        for (int i = 1; i < usage.length; i++) {
            while (!queue.isEmpty() && Math.abs(queue.peekLast() - usage[i]) > threshold) {
                queue.pollLast();
            }
            queue.push(usage[i]);
            maxStable = Math.max(maxStable, queue.size());
        }

        return maxStable;
    }
}
