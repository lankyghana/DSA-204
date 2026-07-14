import java.util.Arrays;

/**
 * Implements searching algorithms: Linear Search and Binary Search.
 */
public class SearchAlgorithms {

    /**
     * Linear Search: scans each element from left to right.
     *
     * @param array  the array to search (may be unsorted)
     * @param target the value to look for
     * @return the index of the target if found, otherwise -1
     */
    public int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Binary Search: repeatedly halves the search space.
     * <p>
     * Binary Search requires a sorted array, so a sorted copy of the input
     * is created before searching. The returned index therefore refers to the
     * position within the sorted array (which is also displayed to the user).
     *
     * @param array  the array to search (does not need to be pre-sorted)
     * @param target the value to look for
     * @return the index of the target within the sorted array, otherwise -1
     */
    public int binarySearch(int[] array, int target) {
        int[] sorted = Arrays.copyOf(array, array.length);
        Arrays.sort(sorted);

        int low = 0;
        int high = sorted.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Returns a sorted copy of the given array. Useful for showing the user the
     * sorted array that Binary Search actually operates on.
     */
    public int[] sortedCopy(int[] array) {
        int[] sorted = Arrays.copyOf(array, array.length);
        Arrays.sort(sorted);
        return sorted;
    }
}
