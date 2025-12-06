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

   /** MERGE SORT IMPLEMENTATION
 * Merge Sort recursively divides list into halves, sorts each half,
 * and finally merges the two sorted halves. It guarantees O(n log n)
 * time performance on all inputs, but requires O(n) auxiliary space.
 * This implementation is stable, preserving order of equal keys.
 * 
 * @param <T>  the type of elements in list, must be comparable
 * @param list list to be sorted
 */
public static <T extends Comparable<? super T>> void mergesort(List<T> list) {
    if (list.size() <= 1) return;

    @SuppressWarnings("unchecked")
    T[] aux = (T[]) new Comparable[list.size()];
    mergesort(list, aux, 0, list.size() - 1);
}

/* Recursive mergesort helper */
private static <T extends Comparable<? super T>> void mergesort(List<T> list, T[] aux, int lo, int hi) {
    if (lo >= hi) return;

    int mid = lo + (hi - lo) / 2;

    // Sort left half
    mergesort(list, aux, lo, mid);

    // Sort right half
    mergesort(list, aux, mid + 1, hi);

    // Merge sorted halves
    merge(list, aux, lo, mid, hi);
}

/* Merge two sorted halves: list[lo..mid] and list[mid+1..hi] */
private static <T extends Comparable<? super T>> void merge(List<T> list, T[] aux, int lo, int mid, int hi) {
    // Copy range into auxiliary array
    for (int i = lo; i <= hi; i++) {
        aux[i] = list.get(i);
    }

    int i = lo;       // pointer for left half
    int j = mid + 1;  // pointer for right half

    // Merge back into original list
    for (int k = lo; k <= hi; k++) {
        if (i > mid) {
            list.set(k, aux[j++]);         // left half exhausted
        } else if (j > hi) {
            list.set(k, aux[i++]);         // right half exhausted
        } else if (aux[i].compareTo(aux[j]) <= 0) {
            list.set(k, aux[i++]);         // take from left
        } else {
            list.set(k, aux[j++]);         // take from right
        }
    }
}


   /** QUICKSORT IMPLEMENTATION
 * Quicksort partitions list around a pivot element so all
 * smaller elements precede it and all larger elements follow it. The
 * process recurses on each partition. Average performance is O(n log n),
 * but worst-case time can degrade to O(n^2) depending on pivot choice.
 * Implementation is in-place and uses first element as pivot.
 * @param <T>  type of elements in the list, must be comparable
 * @param list list to be sorted
 */
public static <T extends Comparable<? super T>> void quicksort(List<T> list) {
    quicksort(list, 0, list.size() - 1);
}

private static <T extends Comparable<? super T>> void quicksort(List<T> list, int lo, int hi) {
    if (lo >= hi) return; // base case: 0 or 1 element

    int pivotIndex = partition(list, lo, hi);

    // Recursively sort elements before & after partition
    quicksort(list, lo, pivotIndex - 1);
    quicksort(list, pivotIndex + 1, hi);
}

/* Partition using 1st element as pivot
   After this method, all elements < pivot are before pivotIndex,
   & all elements >= pivot are after pivotIndex.
*/
private static <T extends Comparable<? super T>> int partition(List<T> list, int lo, int hi) {
    T pivot = list.get(lo);
    int i = lo + 1;
    int j = hi;

    while (i <= j) {
        // Move i forward while list[i] < pivot
        while (i <= hi && list.get(i).compareTo(pivot) < 0) {
            i++;
        }

        // Move j backward while list[j] >= pivot
        while (j > lo && list.get(j).compareTo(pivot) >= 0) {
            j--;
        }

        // Swap elements that are on the wrong side of the pivot
        if (i < j) {
            swap(list, i, j);
        }
    }

    // Place pivot to its correct position
    swap(list, lo, j);
    return j; // return pivot's final index
}

/* Simple swap utility */
private static <T> void swap(List<T> list, int i, int j) {
    T tmp = list.get(i);
    list.set(i, list.get(j));
    list.set(j, tmp);
}

   /** TREE SORT IMPLEMENTATION
 * Sorts list using Tree Sort, implemented w an AVL tree.
 * Each element is inserted into a self-balancing binary search tree.
 * an in-order traversal then emits elements in sorted order. The AVL
 * structure maintains O(log n) insertion and lookup time, ensuring an
 * overall O(n log n) runtime. This algorithm is stable in practice and
 * doesnt require additional array space beyond tree nodes.
 */
public static <T extends Comparable<? super T>> void treesort(List<T> list) {
    if (list.size() <= 1) return;

    AVLTree<T> tree = new AVLTree<>();

    // Insert all elements into AVL tree
    for (T item : list) {
        tree.insert(item);
    }

    // Clear the list and refill using in-order traversal
    list.clear();
    tree.inOrder(list); // writes sorted elements back into list
}


  /** AVL TREE SUPPORT STRUCTURES 
   */

private static class AVLNode<T extends Comparable<? super T>> {
    T key;
    int height;
    AVLNode<T> left, right;

    AVLNode(T key) {
        this.key = key;
        this.height = 1; // new node starts as leaf
    }
}

private static class AVLTree<T extends Comparable<? super T>> {
    private AVLNode<T> root;

    public void insert(T key) { // Public insert wrapper
        root = insert(root, key);
    }

    private AVLNode<T> insert(AVLNode<T> node, T key) { //Recursive AVL insert
        if (node == null) return new AVLNode<>(key);

        if (key.compareTo(node.key) < 0)
            node.left = insert(node.left, key);
        else
            node.right = insert(node.right, key);

        updateHeight(node);
        return rebalance(node);
    }

    public void inOrder(List<T> list) { // In order traversal writes sorted output into list
        inOrder(root, list);
    }

    private void inOrder(AVLNode<T> node, List<T> list) {
        if (node != null) {
            inOrder(node.left, list);
            list.add(node.key);
            inOrder(node.right, list);
        }
    }

    /** AVL HELPER METHODS
     */

    private int height(AVLNode<T> node) {
        return (node == null) ? 0 : node.height; // Height of null node = 0
    }

    private void updateHeight(AVLNode<T> node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));  // Height = 1 + max height of children. Recomputed after any structural change
    } 

    private int getBalance(AVLNode<T> node) {
        return height(node.left) - height(node.right);
    }

    private AVLNode<T> rebalance(AVLNode<T> node) { //  // Determine if imbalance exists
        int balance = getBalance(node);

        // Left-heavy
        // If left subtree right-heavy perform double rotation
        if (balance > 1) {
            if (getBalance(node.left) < 0) {
                node.left = rotateLeft(node.left); // convert to LL case
            }
            return rotateRight(node);
        }

        // Right-heavy
        // If right subtree left-heavy perform double rotation
        if (balance < -1) {
            if (getBalance(node.right) > 0) {
                node.right = rotateRight(node.right); // convert to RR case
            }
            return rotateLeft(node);
        }

        return node; // Already balanced thenn no rotation needed
    }

/* Rotations
   Single rotations restructure tree locally so heights differ
   by at most one while maintaining BST ordering.
   Operations run in O(1) time. */
    private AVLNode<T> rotateLeft(AVLNode<T> z) {
        // left rotation around z
        AVLNode<T> y = z.right;
        z.right = y.left;
        y.left = z;

        updateHeight(z); // After rotation update heights bottom-up
        updateHeight(y);
        return y; // y becomes new root of this subtree
    }

    private AVLNode<T> rotateRight(AVLNode<T> y) {
        // right rotation around y
        AVLNode<T> x = y.left;
        y.left = x.right;
        x.right = y; 

        updateHeight(y); // update heights bottom-up
        updateHeight(x);
        return x; // x becomes new root of subtree
    }
}

  /** TIMSORT-INSPIRED HYBRID SORT 
 * Sorts list using a hybrid algorithm inspired by Timsort.
 * List is divided into small runs, each run is optimized with
 * insertion sort, and adjacent runs are merged. The hybrid approach
 * makes use of the existing order in the data and should theoretically perform well
 * in real world scenarios and often surpassing classical O(n log n) sorts.
 * While theoretical bound remains O(n log n), partially sorted
 * inputs may approach linear performance.
 *
 * @param <T>  type of elements in the list (must be comparable)
 * @param list list to be sorted
 */

public static <T extends Comparable<? super T>> void timsortHybrid(List<T> list) {
    int n = list.size();
    if (n <= 1) return;

    final int RUN = 32; // threshold for insertion sort on small runs

    // First step: Sort small chunks using insertion sort
    for (int i = 0; i < n; i += RUN) {
        insertionSort(list, i, Math.min(i + RUN - 1, n - 1));
    }

    // Second: Merge sorted runs
    for (int size = RUN; size < n; size *= 2) {
        for (int left = 0; left < n; left += 2 * size) {
            int mid = Math.min(left + size - 1, n - 1);
            int right = Math.min(left + 2 * size - 1, n - 1);

            if (mid < right) {
                mergeRuns(list, left, mid, right);
            }
        }
    }
}

/* Insertion sort used for small runs */
private static <T extends Comparable<? super T>> void insertionSort(List<T> list, int lo, int hi) {
    for (int i = lo + 1; i <= hi; i++) {
        T key = list.get(i);
        int j = i - 1;

        // Shift elements until correct position found
        while (j >= lo && list.get(j).compareTo(key) > 0) {
            list.set(j + 1, list.get(j));
            j--;
        }
        list.set(j + 1, key);
    }
}

/* Merge adjacent runs */
private static <T extends Comparable<? super T>> void mergeRuns(List<T> list, int lo, int mid, int hi) {
    int leftSize = mid - lo + 1;
    int rightSize = hi - mid;

    @SuppressWarnings("unchecked")
    T[] left = (T[]) new Comparable[leftSize];
    @SuppressWarnings("unchecked")
    T[] right = (T[]) new Comparable[rightSize];

    // Copy data into temp arrays
    for (int i = 0; i < leftSize; i++)
        left[i] = list.get(lo + i);
    for (int j = 0; j < rightSize; j++)
        right[j] = list.get(mid + 1 + j);

    // Merge back into original list
    int i = 0, j = 0, k = lo;

    while (i < leftSize && j < rightSize) {
        if (left[i].compareTo(right[j]) <= 0) {
            list.set(k++, left[i++]);
        } else {
            list.set(k++, right[j++]);
        }
    }

    // Copy remaining elements
    while (i < leftSize) list.set(k++, left[i++]);
    while (j < rightSize) list.set(k++, right[j++]);
}


    /*
 MAIN: Experiment Driver
 * Runs performance experiment for each of the sorting algorithm.
 * Generates an identical random dataset for Heapsort, Merge Sort,
 * Quicksort, Tree Sort, and the Timsort-inspired hybrid. Each algorithm is
 * timed using System.currentTimeMillis(), and elapsed durations
 * are printed. This provides reasonable evidence of relative performance
 * under shared workload.
 *
 * @param args unused command-line arguments
 */
    public static void main(String[] args) { // 45,000 elements to amplify performance differences w/o excess runtime

        final int N = 45000; // dataset size
        Random r = new Random();

        // base dataset  (unsorted)
        ArrayList<Integer> base = new ArrayList<>();
        for (int i = 0; i < N; i++)
            base.add(r.nextInt());

        // identical copies for each algorithm
        List<Integer> a1 = new ArrayList<>(base);
        List<Integer> a2 = new ArrayList<>(base);
        List<Integer> a3 = new ArrayList<>(base);
        List<Integer> a4 = new ArrayList<>(base);
        List<Integer> a5 = new ArrayList<>(base);

        // time heapsort
        long start = System.currentTimeMillis();
        heapsort(a1);
        long end = System.currentTimeMillis();
        long heapTime = end - start;

        // time mergesort
        start = System.currentTimeMillis();
        mergesort(a2);
        end = System.currentTimeMillis();
        long mergeTime = end - start;

        // time quicksort
        start = System.currentTimeMillis();
        quicksort(a3);
        end = System.currentTimeMillis();
        long quickTime = end - start;

        // time treesort
        start = System.currentTimeMillis();
        treesort(a4);
        end = System.currentTimeMillis();
        long treeTime = end - start;

        // time hybrid
        start = System.currentTimeMillis();
        timsortHybrid(a5);
        end = System.currentTimeMillis();
        long hybridTime = end - start;

        System.out.println("Heapsort:             " + heapTime + " ms");
        System.out.println("Merge Sort:           " + mergeTime + " ms");
        System.out.println("Quicksort:            " + quickTime + " ms");
        System.out.println("Tree Sort:            " + treeTime + " ms");
        System.out.println("Timsort Hybrid:       " + hybridTime + " ms");
    }
}
