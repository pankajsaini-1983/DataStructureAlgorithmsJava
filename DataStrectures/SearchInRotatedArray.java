public class SearchInRotatedArray {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            // Found the target
            if (nums[mid] == target) {
                return mid;
            }
            
            // Check if left half is sorted
            if (nums[left] <= nums[mid]) {
                // Left half is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    // Target is in sorted left half
                    right = mid - 1;
                } else {
                    // Target is in right half
                    left = mid + 1;
                }
            } else {
                // Right half must be sorted
                if (target > nums[mid] && target <= nums[right]) {
                    // Target is in sorted right half
                    left = mid + 1;
                } else {
                    // Target is in left half
                    right = mid - 1;
                }
            }
        }
        
        return -1; // Target not found
    }
    
    // Extended version with tracing
    public int searchWithTrace(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int steps = 0;
        
        System.out.println("Searching for " + target + " in rotated array");
        
        while (left <= right) {
            steps++;
            int mid = left + (right - left) / 2;
            
            System.out.println("\nStep " + steps + ":");
            System.out.println("  Search range: left=" + left + ", right=" + right);
            System.out.println("  Mid index=" + mid + ", value=" + nums[mid]);
            
            if (nums[mid] == target) {
                System.out.println("  Found target at index " + mid + "!");
                return mid;
            }
            
            // Check which half is sorted
            if (nums[left] <= nums[mid]) {
                System.out.println("  Left half [" + left + "-" + mid + "] is sorted");
                if (target >= nums[left] && target < nums[mid]) {
                    System.out.println("  Target " + target + " is between nums[left]=" + 
                                     nums[left] + " and nums[mid]=" + nums[mid]);
                    System.out.println("  Searching in left half");
                    right = mid - 1;
                } else {
                    System.out.println("  Target " + target + " is NOT in left half");
                    System.out.println("  Searching in right half");
                    left = mid + 1;
                }
            } else {
                System.out.println("  Right half [" + mid + "-" + right + "] is sorted");
                if (target > nums[mid] && target <= nums[right]) {
                    System.out.println("  Target " + target + " is between nums[mid]=" + 
                                     nums[mid] + " and nums[right]=" + nums[right]);
                    System.out.println("  Searching in right half");
                    left = mid + 1;
                } else {
                    System.out.println("  Target " + target + " is NOT in right half");
                    System.out.println("  Searching in left half");
                    right = mid - 1;
                }
            }
        }
        
        System.out.println("\nTarget " + target + " not found in array");
        return -1;
    }
    
    // Example usage
    public static void main(String[] args) {
        SearchInRotatedArray solution = new SearchInRotatedArray();
        
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        
        System.out.println("Array: [4, 5, 6, 7, 0, 1, 2]");
        System.out.println("(This was originally [0, 1, 2, 4, 5, 6, 7] rotated at position 4)");
        
        // Search for various targets
        int[] targets = {0, 3, 5, 7, 1};
        
        for (int target : targets) {
            System.out.println("\n=== Searching for " + target + " ===");
            int result = solution.searchWithTrace(nums, target);
            System.out.println("Result: " + (result >= 0 ? "Found at index " + result : "Not found"));
        }
        
        // Visual explanation
        System.out.println("\n\nKey Insight:");
        System.out.println("The array has two sorted halves:");
        System.out.println("  First half: [4, 5, 6, 7] (positions 0-3)");
        System.out.println("  Second half: [0, 1, 2] (positions 4-6)");
        System.out.println("\nAt each step, we determine which half is sorted,");
        System.out.println("then check if our target is in that sorted range.");
        System.out.println("If yes, we search there. If no, we search the other half.");
    }
}
