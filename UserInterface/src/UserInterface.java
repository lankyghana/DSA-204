import java.util.Arrays;
import java.util.Scanner;

/**
 * Console-based program that lets the user perform searching and sorting
 * operations on a list of integers.
 * <p>
 * The program keeps running until the user chooses to exit from the main menu.
 */
public class UserInterface {

    private final Scanner scanner = new Scanner(System.in);
    private final SearchAlgorithms searcher = new SearchAlgorithms();
    private final SortingAlgorithms sorter = new SortingAlgorithms();

    public static void main(String[] args) {
        new UserInterface().run();
    }

    /** Main program loop: shows the menu until the user exits. */
    public void run() {
        System.out.println("======================================");
        System.out.println("   Searching & Sorting Program");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> handleSearching();
                case 2 -> handleSorting();
                case 3 -> {
                    running = false;
                    System.out.println("\nGoodbye! Thanks for using the program.");
                }
                default -> System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n---------- MAIN MENU ----------");
        System.out.println("1. Searching");
        System.out.println("2. Sorting");
        System.out.println("3. Exit");
    }

    // ------------------------------------------------------------------
    // Searching
    // ------------------------------------------------------------------

    private void handleSearching() {
        int[] numbers = readIntArray();
        if (numbers.length == 0) {
            System.out.println("No numbers entered. Returning to main menu.");
            return;
        }

        System.out.println("\n---------- SEARCH MENU ----------");
        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search");
        int choice = readInt("Choose a search algorithm: ");

        int target = readInt("Enter the value to search for: ");

        switch (choice) {
            case 1 -> {
                int index = searcher.linearSearch(numbers, target);
                reportSearchResult("Linear Search", numbers, target, index);
            }
            case 2 -> {
                // Binary Search needs a sorted array; show the sorted array used.
                int[] sorted = searcher.sortedCopy(numbers);
                System.out.println("Array sorted for Binary Search: " + Arrays.toString(sorted));
                int index = searcher.binarySearch(numbers, target);
                reportSearchResult("Binary Search", sorted, target, index);
            }
            default -> System.out.println("Invalid search choice. Returning to main menu.");
        }
    }

    private void reportSearchResult(String algorithmName, int[] array, int target, int index) {
        System.out.println("\n>> " + algorithmName + " result:");
        if (index >= 0) {
            System.out.println("   Value " + target + " was found at index " + index
                    + " (position " + (index + 1) + ") in " + Arrays.toString(array));
        } else {
            System.out.println("   Value " + target + " was NOT found in the list.");
        }
    }

    // ------------------------------------------------------------------
    // Sorting
    // ------------------------------------------------------------------

    private void handleSorting() {
        int[] numbers = readIntArray();
        if (numbers.length == 0) {
            System.out.println("No numbers entered. Returning to main menu.");
            return;
        }

        System.out.println("\n---------- SORT MENU ----------");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");
        int choice = readInt("Choose a sorting algorithm: ");

        int[] sorted;
        String name;
        switch (choice) {
            case 1 -> { sorted = sorter.bubbleSort(numbers);    name = "Bubble Sort"; }
            case 2 -> { sorted = sorter.selectionSort(numbers); name = "Selection Sort"; }
            case 3 -> { sorted = sorter.insertionSort(numbers); name = "Insertion Sort"; }
            case 4 -> { sorted = sorter.mergeSort(numbers);     name = "Merge Sort"; }
            case 5 -> { sorted = sorter.quickSort(numbers);     name = "Quick Sort"; }
            default -> {
                System.out.println("Invalid sort choice. Returning to main menu.");
                return;
            }
        }

        System.out.println("\n>> " + name + " result:");
        System.out.println("   Original: " + Arrays.toString(numbers));
        System.out.println("   Sorted:   " + Arrays.toString(sorted));
    }

    // ------------------------------------------------------------------
    // Input helpers
    // ------------------------------------------------------------------

    /**
     * Reads a whole line of space-separated integers from the user and returns
     * them as an array. Non-integer tokens are skipped with a warning.
     */
    private int[] readIntArray() {
        while (true) {
            System.out.print("\nEnter a list of integers separated by spaces: ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("You did not enter anything. Please try again.");
                continue;
            }

            String[] tokens = line.split("\\s+");
            int[] numbers = new int[tokens.length];
            int count = 0;
            for (String token : tokens) {
                try {
                    numbers[count] = Integer.parseInt(token);
                    count++;
                } catch (NumberFormatException e) {
                    System.out.println("   '" + token + "' is not a valid integer and was skipped.");
                }
            }

            if (count == 0) {
                System.out.println("No valid integers were entered. Please try again.");
                continue;
            }
            return Arrays.copyOf(numbers, count);
        }
    }

    /** Reads a single integer, re-prompting until valid input is given. */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
