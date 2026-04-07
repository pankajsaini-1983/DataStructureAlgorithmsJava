public class MaximumSubArray {

    public int maxSubArray(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        // int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};    
        int currentSum = nums[0];
        int maxSum = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            // Decision: start new at nums[i] or extend current subarray?
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            System.out.println("currentSum:"+currentSum+" nums[i]:"+nums[i]);
            // Update maximum sum if current sum is better
            maxSum = Math.max(maxSum, currentSum);
            System.out.println("currentSum:"+currentSum+" maxSum:" + maxSum);
        }
        
        return maxSum;
    }
    
    // Extended version that also tracks the subarray indices
    public int maxSubArrayWithIndices(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        
        int currentSum = nums[0];
        int maxSum = nums[0];
        int start = 0, end = 0;
        int tempStart = 0;
        
        for (int i = 1; i < nums.length; i++) {
            // Decision point
            if (nums[i] > currentSum + nums[i]) {
                // Start new subarray here
                currentSum = nums[i];
                tempStart = i;
            } else {
                // Extend current subarray
                currentSum = currentSum + nums[i];
            }
            
            // Update maximum sum and indices if needed
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
            System.out.println("---> currentSum:"+currentSum+" maxSum:"+maxSum+" start:"+start+" tempStart:"+tempStart +" end:"+end);
        }
        
        System.out.println("Maximum subarray: from index " + start + " to " + end);
        System.out.print("Elements: [");
        for (int i = start; i <= end; i++) {
            System.out.print(nums[i] + (i < end ? ", " : ""));
        }
        System.out.println("]");
        
        return maxSum;
    }
    public int maxSubArrayKadaneAlgo(int[] nums) {
        // Let's trace through the algorithm
        System.out.println("\nTracing Kadane's Algorithm:");
        int currentSum = nums[0];
        int maxSumTrace = nums[0];
        
        System.out.println("Start: currentSum = " + currentSum + ", maxSum = " + maxSumTrace);
        
        for (int i = 1; i < nums.length; i++) {
            System.out.print("\nDay " + (i+1) + " (value " + nums[i] + "): ");
            
            int option1 = nums[i]; // Start new
            int option2 = currentSum + nums[i]; // Extend
            
            if (option1 > option2) {
                System.out.print("Better to start new (" + option1 + " > " + option2 + ")");
                currentSum = option1;
            } else {
                System.out.print("Better to extend (" + option2 + " >= " + option1 + ")");
                currentSum = option2;
            }
            
            if (currentSum > maxSumTrace) {
                maxSumTrace = currentSum;
                System.out.print(" -> New maxSum = " + maxSumTrace);
            }
        }
        return maxSumTrace;
    }
    
    // Example usage
    public static void main(String[] args) {
        MaximumSubArray solution = new MaximumSubArray();
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        
        int maxSum = solution.maxSubArray(nums);
        System.out.println("Maximum subarray sum: " + maxSum);
        
        System.out.println("\nWith indices:");
        solution.maxSubArrayWithIndices(nums);
        
        int maxSumTrace = solution.maxSubArrayKadaneAlgo(nums);
        
        System.out.println("\n\nFinal maximum sum: " + maxSumTrace);
    }
}

