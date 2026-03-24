package behavioral.strategy;

/**
 * STRATEGY INTERFACE — SortStrategy
 *
 * Defines the algorithm contract. Any concrete strategy must implement this.
 * The context (Sorter) uses this interface — it never depends on a specific
 * sorting algorithm. You can swap strategies at runtime.
 *
 * Without Strategy:
 * if (type == "bubble") { ...bubble code... }
 * else if (type == "quick") { ...quicksort code... }
 * ← Adding merge sort means editing this class, which violates Open/Closed
 *
 * With Strategy:
 * sorter.setStrategy(new QuickSort()); // swap at runtime, no if/else
 *
 * In Java 8+, a single-method interface like this can be used as a
 * functional interface — you can pass a lambda instead of a class!
 * sorter.setStrategy(arr -> Arrays.sort(arr)); // lambda AS a strategy
 */
@FunctionalInterface
public interface SortStrategy {
    /**
     * Sort the array in-place in ascending order.
     * 
     * @param array The array to sort (modified directly)
     */
    void sort(int[] array);
}
