package behavioral.strategy;

/**
 * CONCRETE STRATEGY: Bubble Sort
 *
 * O(n²) — good for nearly sorted, tiny arrays.
 * Terrible for large data, but simple to understand.
 */
public class BubbleSort implements SortStrategy {

    @Override
    public void sort(int[] array) {
        int n = array.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int tmp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = tmp;
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped)
                break; // optimization: already sorted
        }
        System.out.println("  [BubbleSort] Complete. Swaps performed: " + swaps);
    }
}
