public class RotateArray {
    // Method 1: Three-reversal approach (most efficient, O(1) extra space)
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // Handle cases where k > n

        if (k == 0)
            return; // No rotation needed

        // Step 1: Reverse entire array
        reverse(nums, 0, n - 1);

        // Step 2: Reverse first k elements
        reverse(nums, 0, k - 1);

        // Step 3: Reverse remaining elements
        reverse(nums, k, n - 1);
    }

    // Helper method to reverse a portion of the array
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            // Swap elements at start and end
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            // Move pointers inward
            start++;
            end--;
        }
        System.out.println("R Arry#1");
        printArray(nums);
    }

    // Method 2: Using extra array (easier to understand)
    public void rotateWithExtraSpace(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        if (k == 0)
            return;

        int[] temp = new int[n];

        // Copy last k elements to beginning of temp
        for (int i = 0; i < k; i++) {
            temp[i] = nums[n - k + i];
        }

        // Copy first n-k elements to end of temp
        for (int i = 0; i < n - k; i++) {
            temp[k + i] = nums[i];
        }

        // Copy back to original array
        System.arraycopy(temp, 0, nums, 0, n);
    }

    private int[] musicalChair(int[] nums, int step) {
        for (int i = 0; (i + step) < nums.length; i = i + step) {
            int steplVal = nums[i + step];
            nums[i + step] = nums[i];
            nums[i] = steplVal;
        }
        return nums;
    }

    // Example usage
    public static void main(String[] args) {
        RotateArray solution = new RotateArray();

        int[] nums = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 };
        int k = 3;

        System.out.println("Original array: ");
        printArray(nums);
        int[] myNum = solution.musicalChair(nums, 4);
        System.out.println("MusicalChair array: ");
        printArray(myNum);
        // System.exit(0);

        // Make a copy for second method
        int[] numsCopy = nums.clone();

        // Method 1: Three-reversal
        solution.rotate(nums, k);
        System.out.println("\nAfter rotating " + k + " positions (three-reversal method):");
        printArray(nums);

        // Method 2: Extra array
        solution.rotateWithExtraSpace(numsCopy, k);
        System.out.println("\nAfter rotating " + k + " positions (extra array method):");
        printArray(numsCopy);

        // Trace through the three-reversal method
        System.out.println("\nTracing the three-reversal method:");
        int[] traceNums = { 1, 2, 3, 4, 5, 6, 7 };
        System.out.print("Start: ");
        printArray(traceNums);

        // Step 1: Reverse entire array
        solution.reverse(traceNums, 0, traceNums.length - 1);
        System.out.print("After reversing entire array: ");
        printArray(traceNums);

        // Step 2: Reverse first k elements
        solution.reverse(traceNums, 0, k - 1);
        System.out.print("After reversing first " + k + " elements: ");
        printArray(traceNums);

        // Step 3: Reverse remaining elements
        solution.reverse(traceNums, k, traceNums.length - 1);
        System.out.print("After reversing remaining elements: ");
        printArray(traceNums);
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
