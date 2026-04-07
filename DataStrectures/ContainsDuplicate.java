import java.util.HashSet;

public class ContainsDuplicate {
    public boolean hasDuplicate(int[] nums) {
        // Create our "notebook" - HashSet to store numbers we've seen
        HashSet<Integer> seenNumbers = new HashSet<>();
        
        for (int num : nums) {
            // Check if we've already seen this number
            if (seenNumbers.contains(num)) {
                return true; // Found a duplicate!
            }
            
            // If not seen, add it to our notebook
            seenNumbers.add(num);
        }
        
        // If we get here, no duplicates were found
        return false;
    }
    
    // Alternative approach using the property that Set doesn't allow duplicates
    public boolean hasDuplicateSimple(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        
        for (int num : nums) {
            // add() returns false if the element already exists
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }
    
    // Example usage
    public static void main(String[] args) {
        ContainsDuplicate solution = new ContainsDuplicate();
        
        int[] nums1 = {1, 2, 3, 1}; // Has duplicate
        int[] nums2 = {1, 2, 3, 4}; // No duplicate
        int[] nums3 = {}; // Empty array
        
        System.out.println("Array [1, 2, 3, 1] has duplicate: " + solution.hasDuplicate(nums1));
        System.out.println("Array [1, 2, 3, 4] has duplicate: " + solution.hasDuplicate(nums2));
        System.out.println("Empty array has duplicate: " + solution.hasDuplicate(nums3));


        
        // Let's see the notebook in action
        System.out.println("\nTracing through [1, 2, 3, 1]:");
        HashSet<Integer> notebook = new HashSet<>();
        for (int i = 0; i < nums1.length; i++) {
            System.out.print("Checking " + nums1[i] + "... ");
            if (notebook.contains(nums1[i])) {
                System.out.println("Already in notebook! DUPLICATE FOUND at position " + i);
                break;
            } else {
                notebook.add(nums1[i]);
                System.out.println("Added to notebook.");
            }
        }
    }
}

// int[] nums1 = {1, 2, 3, 4}; // Has duplicate
// int[] nums2 = {1, 2, 3, 4}; // No duplicate
// int[] nums3 = {}; // Empty array
// HashSet<Integer> set = new HashSet<>();
// for(int i=0;i<nums1.length;i++){
// if(set.contains(nums1[i])){
// System.out.println(nums1[i]+" Duplicate....");
// }else{
// set.add(nums1[i]);
// }
// }