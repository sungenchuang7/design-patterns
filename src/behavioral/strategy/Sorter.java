package behavioral.strategy;

import java.util.Arrays;

/**
 * CONTEXT — Sorter
 *
 * The context uses the strategy. It doesn't know which algorithm it's using —
 * it just calls strategy.sort(). You can change the strategy at any time.
 */
public class Sorter {

    private SortStrategy strategy;

    public Sorter(SortStrategy strategy) {
        this.strategy = strategy;
    }

    /** Change the sort algorithm at runtime — no other code changes needed */
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
        System.out.println("  [Sorter] Strategy changed to: " + strategy.getClass().getSimpleName());
    }

    public int[] sort(int[] array) {
        int[] copy = Arrays.copyOf(array, array.length); // don't modify original
        System.out.println("  [Sorter] Using: " + strategy.getClass().getSimpleName());
        System.out.println("  [Sorter] Before: " + Arrays.toString(copy));
        strategy.sort(copy);
        System.out.println("  [Sorter] After:  " + Arrays.toString(copy));
        return copy;
    }
}
