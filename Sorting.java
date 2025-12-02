import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Sorting {

    /** HEAPSORT IMPLEMENTATION
 * Sorts given list using Heapsort algorithm.
 * Heapsort first builds max heap from input & then repeatedly
 * extracts largest element, placing it at end of the list.
 * This algorithm operates in-place and guarantees O(n log n) time in
all cases, without requiring additional memory.
 *
 * @param <T>  the type of elements in list, must be comparable
 * @param list the list to be sorted
 */

public static <T extends Comparable<? super T>> void heapsort(List<T> list) {
    int n = list.size();

    // Build max heap (rearrange list)
    for (int i = n / 2 - 1; i >= 0; i--) {
        siftDown(list, i, n);
    }

    // One by one extract elements from heap
    for (int end = n - 1; end > 0; end--) {
        // Move current root to end (swap max element to final position)
        T tmp = list.get(0);
        list.set(0, list.get(end));
        list.set(end, tmp);

        // Restore heap property on reduced heap
        siftDown(list, 0, end);
    }
}

/* Helper method: restores heap property by sifting down element at index i */
private static <T extends Comparable<? super T>> void siftDown(List<T> list, int i, int heapSize) {
    while (true) {
        int left = 2 * i + 1;      // index of left child
        int right = 2 * i + 2;     // index of right child
        int largest = i;           // assume current node is largest

        // If left child > root
        if (left < heapSize && list.get(left).compareTo(list.get(largest)) > 0) {
            largest = left;
        }

        // If right child > the largest so far
        if (right < heapSize && list.get(right).compareTo(list.get(largest)) > 0) {
            largest = right;
        }

        // If largest is still i, heap property holds — stop
        if (largest == i) break;

        // Otherwise, swap and continue sifting
        T tmp = list.get(i);
        list.set(i, list.get(largest));
        list.set(largest, tmp);

        i = largest; // continue from new position
    }
}

