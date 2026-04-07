public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int insertPosition = 0; // Where to put the next non-zero element

        // First pass: Move all non-zero elements to the front
        for (int current = 0; current < nums.length; current++) {
            if (nums[current] != 0) {
                // Put non-zero element at insertPosition
                nums[insertPosition] = nums[current];
                insertPosition++;
            }
        }

        // Second pass: Fill remaining positions with zeroes
        for (int i = insertPosition; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    // Alternative: One-pass solution with swapping
    public void moveZeroesWithSwap(int[] nums) {
        int nonZeroPointer = 0;
        // System.out.println("###################");
        // printArray(nums);
        for (int current = 0; current < nums.length; current++) {
            if (nums[current] != 0) {
                // Swap current element with element at nonZeroPointer
                int temp = nums[nonZeroPointer];
                nums[nonZeroPointer] = nums[current];
                nums[current] = temp;
                nonZeroPointer++;
                // System.out.println("current:" + current + " nonZeroPointer:" + nonZeroPointer + " temp:" + temp);
            }
            // System.out.println("--------->");
            // printArray(nums);
        }
    }

    // Example usage
    public static void main(String[] args) {
        MoveZeroes solution = new MoveZeroes();

        int[] nums1 = { 0, 1, 0, 3, 12 };
        int[] nums2 = nums1.clone(); // Copy for second method

        System.out.println("Original array: ");
        printArray(nums1);

        // Method 1: Two-pass approach
        solution.moveZeroes(nums1);
        System.out.println("\nAfter moving zeroes (two-pass method):");
        printArray(nums1);

        // Method 2: One-pass with swapping
        solution.moveZeroesWithSwap(nums2);
        System.out.println("\nAfter moving zeroes (one-pass swap method):");
        printArray(nums2);

        // Trace through the algorithm
        System.out.println("\nTracing the two-pass algorithm:");
        int[] traceNums = { 0, 1, 0, 3, 12 };
        System.out.print("Start: ");
        printArray(traceNums);

        // First pass: Move non-zero elements
        int insertPos = 0;
        System.out.println("\nFirst pass - Moving non-zero elements:");
        for (int i = 0; i < traceNums.length; i++) {
            System.out.print("  Checking position " + i + " (value " + traceNums[i] + "): ");
            if (traceNums[i] != 0) {
                System.out.println("Non-zero! Put at position " + insertPos);
                traceNums[insertPos] = traceNums[i];
                insertPos++;
            } else {
                System.out.println("Zero - skip");
            }
            System.out.print("    Array now: ");
            printArray(traceNums);
        }

        // Second pass: Fill with zeroes
        System.out.println("\nSecond pass - Filling with zeroes from position " + insertPos + ":");
        for (int i = insertPos; i < traceNums.length; i++) {
            traceNums[i] = 0;
            System.out.print("  Position " + i + " = 0: ");
            printArray(traceNums);
        }
    }

    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
