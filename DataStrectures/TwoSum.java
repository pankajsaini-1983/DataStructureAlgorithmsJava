
import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        // Create our "notebook" - HashMap to store number and its index
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int currentNumber = nums[i];
            int neededPartner = target - currentNumber;
            // Check if we've already seen the partner we need

            if (map.containsKey(neededPartner)) {
                // Found the pair! Return both indices
                System.out.println("----> neededPartner:"+neededPartner +" i:"+i);
                return new int[] {map.get(neededPartner), i};
            }
            
            // If not found, add current number to our notebook
            map.put(currentNumber, i);
            System.out.println("Add in Map: currentNumber "+ currentNumber +" i:"+i);
        }
        
        // If we get here, no pair was found
        return new int[] {-1, -1};
    }
    
    // Example usage
    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int[] nums = {0, 2, 8, 11, 15,7 ,6,7};
        int target = 9;
        int[] result = solution.twoSum(nums, target);
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
        System.out.println("Numbers: " + nums[result[0]] + " + " +  nums[result[1]] + " = " + target);
    }
}



