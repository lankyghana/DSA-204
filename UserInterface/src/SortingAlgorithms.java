/**
 * Implements sorting algorithms: Bubble, Selection, Insertion, Merge and Quick sort.
 * <p>
 * Every method sorts a copy of the input array and returns the sorted copy,
 * so the caller's original array is never modified.
 */
public class SortingAlgorithms {

    /**
     * Bubble Sort: repeatedly swaps adjacent out-of-order elements.
     */
    public int[] bubbleSort(int[] input) {
        int[] array = input.clone();
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    swap(array, j, j + 1);
                    swapped = true;
                }
            }
            // If no swaps happened, the array is already sorted.
            if (!swapped) {
                break;
            }
        }
        return array;
    }

    /**
     * Selection Sort: repeatedly selects the smallest remaining element.
     */
    public int[] selectionSort(int[] input) {
        int[] array = input.clone();
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            swap(array, i, minIndex);
        }
        return array;
    }

    /**
     * Insertion Sort: builds the sorted portion one element at a time.
     */
    public int[] insertionSort(int[] input) {
        int[] array = input.clone();
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return array;
    }

    /**
     * Merge Sort: divides the array in half, sorts each half, then merges them.
     */
    public int[] mergeSort(int[] input) {
        int[] array = input.clone();
        if (array.length <= 1) {
            return array;
        }
        mergeSortRecursive(array, 0, array.length - 1);
        return array;
    }

    private void mergeSortRecursive(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortRecursive(array, left, mid);
        mergeSortRecursive(array, mid + 1, right);
        merge(array, left, mid, right);
    }

    private void merge(int[] array, int left, int mid, int right) {
        int[] leftPart = new int[mid - left + 1];
        int[] rightPart = new int[right - mid];

        for (int i = 0; i < leftPart.length; i++) {
            leftPart[i] = array[left + i];
        }
        for (int i = 0; i < rightPart.length; i++) {
            rightPart[i] = array[mid + 1 + i];
        }

        int i = 0;
        int j = 0;
        int k = left;
        while (i < leftPart.length && j < rightPart.length) {
            if (leftPart[i] <= rightPart[j]) {
                array[k++] = leftPart[i++];
            } else {
                array[k++] = rightPart[j++];
            }
        }
        while (i < leftPart.length) {
            array[k++] = leftPart[i++];
        }
        while (j < rightPart.length) {
            array[k++] = rightPart[j++];
        }
    }

    /**
     * Quick Sort: partitions around a pivot, then sorts each partition.
     */
    public int[] quickSort(int[] input) {
        int[] array = input.clone();
        quickSortRecursive(array, 0, array.length - 1);
        return array;
    }

    private void quickSortRecursive(int[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSortRecursive(array, low, pivotIndex - 1);
            quickSortRecursive(array, pivotIndex + 1, high);
        }
    }

    private int partition(int[] array, int low, int high) {
        int pivot = array[high]; // use the last element as the pivot
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    /** Swaps the elements at positions i and j. */
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
