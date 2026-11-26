import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MinutesUntilSlower {

    static void main(final String[] args) {
        printAndEvaluate(new int[]{45, 50, 47, 46, 55, 49}); // Expected: [1, 3, 2, 1, 0, 0]
        printAndEvaluate(new int[]{1, 4, 6, 7, 3, 2, 9, 3}); // Expected: [1, 1, 1, 3, 2, 1, 0, 0]
        printAndEvaluate(new int[]{10, 20, 30}); // Expected: [1, 1, 0]
        printAndEvaluate(new int[]{30, 20, 10}); // Expected: [0, 0, 0]
        printAndEvaluate(new int[]{10, 10, 20}); // Expected: [2, 1, 0]
        printAndEvaluate(new int[]{50, 50, 50}); // Expected: [0, 0, 0]
        printAndEvaluate(new int[]{5, 6, 6, 7}); // Expected: [1, 2, 1, 0]
        printAndEvaluate(new int[]{42}); // Expected: [0]
        printAndEvaluate(new int[]{}); // Expected: []
    }

    public static void printAndEvaluate(final int[] input) {
        System.out.println(
                Arrays.toString(input) + " -> " +
                        Arrays.toString(minutesUntilSlower(input))
        );
    }

    private static int[] minutesUntilSlower(final int[] input) {
        final Deque<QueueItem> queue = new ArrayDeque<>();

        if (input.length == 0) {
            return new int[]{};
        }

        int[] result = new int[input.length];

        queue.push(new QueueItem(0, input[0]));

        for (int i = 1; i < input.length; i++) {
            while (!queue.isEmpty() && queue.peekFirst().minute < input[i]) {
                final QueueItem peekedItem = queue.pollFirst();
                result[peekedItem.index] = i - peekedItem.index;
            }
            queue.push(new QueueItem(i, input[i]));
        }
        return result;
    }

    record QueueItem(int index, int minute) {
    }
}
