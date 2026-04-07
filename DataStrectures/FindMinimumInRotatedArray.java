public class FindMinimumInRotatedArray {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        
        // If array is not rotated, first element is minimum
        if (nums[left] < nums[right]) {
            return nums[left];
        }
        
        // Binary search for minimum
        while (left < right) {
            int mid = left + (right - left) / 2;
            System.out.println("--------------> "+left);
            if (nums[mid] > nums[right]) {
                // Minimum is in right half
                left = mid + 1;
            } else {
                // Minimum is in left half (including mid)
                right = mid;
            }
        }
        
        return nums[left];
    }
    
    // Extended version that finds both minimum and rotation point
    public int findMinWithDetails(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        
        // Check if array is not rotated
        if (nums[left] <= nums[right]) {
            System.out.println("Array is not rotated. Minimum is at position 0.");
            return nums[left];
        }
        
        int steps = 0;
        while (left < right) {
            steps++;
            int mid = left + (right - left) / 2;
            
            System.out.println("\nStep " + steps + ":");
            System.out.println("  left=" + left + " (value " + nums[left] + ")");
            System.out.println("  right=" + right + " (value " + nums[right] + ")");
            System.out.println("  mid=" + mid + " (value " + nums[mid] + ")");
            
            if (nums[mid] > nums[right]) {
                System.out.println("  nums[mid] (" + nums[mid] + ") > nums[right] (" + 
                                 nums[right] + ") → minimum is in right half");
                left = mid + 1;
            } else {
                System.out.println("  nums[mid] (" + nums[mid] + ") <= nums[right] (" + 
                                 nums[right] + ") → minimum is in left half (including mid)");
                right = mid;
            }
        }
        
        System.out.println("\nFound minimum " + nums[left] + " at position " + left);
        System.out.println("Array was rotated at position " + left);
        return nums[left];
    }
    
    // Example usage
    public static void main(String[] args) {
        FindMinimumInRotatedArray solution = new FindMinimumInRotatedArray();
        
        int[] nums1 = {4, 5, 6, 7, 0, 1, 2}; // Rotated
        int[] nums2 = {0, 1, 2, 4, 5, 6, 7}; // Not rotated
        int[] nums3 = {3, 4, 5, 1, 2}; // Rotated
        
        System.out.println("Array [4, 5, 6, 7, 0, 1, 2]:");
        int min1 = solution.findMin(nums1);
        System.out.println("Minimum: " + min1);
        
        System.out.println("\nArray [0, 1, 2, 4, 5, 6, 7]:");
        int min2 = solution.findMin(nums2);
        System.out.println("Minimum: " + min2);
        
        System.out.println("\nArray [3, 4, 5, 1, 2]:");
        int min3 = solution.findMin(nums3);
        System.out.println("Minimum: " + min3);
        
        // Trace through the algorithm
        System.out.println("\n\nTracing the algorithm for [4, 5, 6, 7, 0, 1, 2]:");
        solution.findMinWithDetails(nums1);
        
        // Visual explanation
        System.out.println("\n\nVisual representation:");
        System.out.println("Original sorted array: [0, 1, 2, 4, 5, 6, 7]");
        System.out.println("Rotated at position 4: [4, 5, 6, 7, 0, 1, 2]");
        System.out.println("Notice the 'dip' where 7 → 0");
        System.out.println("Binary search finds this dip efficiently!");
    }
}

// int[] nums1 = { 4, 5, 6, 7, 0, 1, 2 }; // expected Result
// int[] nums2 = { 0, 1, 2, 4, 5, 6, 7 }; // Not rotated
// int[] nums3 = { 3, 4, 5, 1, 2 }; // Rotated
// int m = 3;
// for (int i = 0; i < nums2.length-m; i++) {
// System.out.println("nums2[i]:"+nums2[i]);
// int tmp = nums2[i];
// nums2[i] = nums2[i+m];
// nums2[i+m] = tmp;
// System.out.println("swaped nums2[i]:"+nums2[i]);
// }
// for (int i = 0; i < nums2.length; i++) {
// System.out.println("nums2[i]:"+nums2[i]);
// }

// int[] nums1 = { 4, 5, 6, 7, 0, 1, 2 }; // expected Result
// int leftPos = 0, rightPos = nums1.length - 1, minVal = Integer.MAX_VALUE, maxVal = 0;
// while (leftPos <= rightPos) {
// if (minVal > nums1[leftPos]) {
// minVal = nums1[leftPos];
// }
// if (minVal > nums1[rightPos]) {
// minVal = nums1[rightPos];
// }
// if (maxVal < nums1[leftPos]) {
// maxVal = nums1[leftPos];
// }
// if (maxVal < nums1[rightPos]) {
// maxVal = nums1[rightPos];
// }
// leftPos++;
// rightPos--;
// }
// System.out.println("minVal: " + minVal + " maxVal:" + maxVal);