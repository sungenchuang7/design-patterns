package behavioral.strategy;

import java.util.Arrays;

/**
 * STRATEGY PATTERN — Demo
 *
 * Demonstrates runtime strategy swapping and the Java 8 lambda shortcut.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       STRATEGY PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] data = { 64, 34, 25, 12, 22, 11, 90, 3, 77, 45 };

        // ─────────────────────────────────────────────────────────────────
        // Start with BubbleSort
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Using BubbleSort ──");
        Sorter sorter = new Sorter(new BubbleSort());
        sorter.sort(data);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Switch to QuickSort at runtime — no new Sorter needed
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Switching to QuickSort (runtime swap) ──");
        sorter.setStrategy(new QuickSort());
        sorter.sort(data);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Switch to MergeSort
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Switching to MergeSort ──");
        sorter.setStrategy(new MergeSort());
        sorter.sort(data);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Java 8 bonus: use a LAMBDA as a strategy!
        // SortStrategy is @FunctionalInterface, so any lambda that takes
        // int[] and returns void IS a valid SortStrategy.
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Lambda as a Strategy (Java 8+) ──");
        sorter.setStrategy(arr -> Arrays.sort(arr)); // standard library sort via lambda
        sorter.sort(data);

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // Real-world use case: pick strategy based on array size
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Adaptive strategy selection ──");
        int[] smallData = { 5, 3, 1, 4, 2 };
        int[] largeData = new int[1000];
        for (int i = 0; i < largeData.length; i++)
            largeData[i] = (int) (Math.random() * 1000);

        adaptiveSort(sorter, smallData);
        System.out.println("Large array (1000 elements) — using MergeSort for guaranteed O(n log n)");
        sorter.setStrategy(new MergeSort());
        // (skipping full print for 1000 elements)
        int[] sortedLarge = sorter.sort(new int[] { 5, 2, 8, 1, 9 });
        System.out.println("  Spot check [5,2,8,1,9] → " + Arrays.toString(sortedLarge));
    }

    /** Choose a sorting algorithm based on array size */
    private static void adaptiveSort(Sorter sorter, int[] data) {
        if (data.length < 10) {
            System.out.println("Small array (< 10) → using BubbleSort");
            sorter.setStrategy(new BubbleSort());
        } else if (data.length < 10_000) {
            System.out.println("Medium array → using QuickSort");
            sorter.setStrategy(new QuickSort());
        } else {
            System.out.println("Large array → using MergeSort");
            sorter.setStrategy(new MergeSort());
        }
        sorter.sort(data);
    }
}
