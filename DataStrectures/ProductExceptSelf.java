public class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        // Pass 1: Calculate left products
        result[0] = 1; // No elements to the left of first element
        for (int i = 1; i < n; i++) {
            // result[i-1] contains product of all elements to the left of i-1
            // Multiply by nums[i-1] to get product of all elements to the left of i
            result[i] = result[i-1] * nums[i-1];
        }
        
        // Pass 2: Calculate right products and combine with left products
        int rightProduct = 1;
        for (int i = n-1; i >= 0; i--) {
            // result[i] already has left product
            // Multiply by rightProduct to get final answer
            result[i] = result[i] * rightProduct;
            
            // Update rightProduct for next iteration
            rightProduct = rightProduct * nums[i];
        }
        
        return result;
    }
    
    // Alternative approach that's easier to understand
    public int[] productExceptSelfEasy(int[] nums) {
        int n = nums.length;
        int[] leftProducts = new int[n];
        int[] rightProducts = new int[n];
        int[] answer = new int[n];
        
        // Calculate left products
        leftProducts[0] = 1;
        for (int i = 1; i < n; i++) {
            leftProducts[i] = leftProducts[i-1] * nums[i-1];
        }
        
        // Calculate right products
        rightProducts[n-1] = 1;
        for (int i = n-2; i >= 0; i--) {
            rightProducts[i] = rightProducts[i+1] * nums[i+1];
        }
        
        // Combine left and right products
        for (int i = 0; i < n; i++) {
            answer[i] = leftProducts[i] * rightProducts[i];
        }
        
        return answer;
    }
    
    // Example usage
    public static void main(String[] args) {
        ProductExceptSelf solution = new ProductExceptSelf();
        int[] nums = {1, 2, 3, 4};
        
        int[] result = solution.productExceptSelf(nums);
        
        System.out.println("Original array: [1, 2, 3, 4]");
        System.out.println("Products except self:");
        for (int i = 0; i < nums.length; i++) {
            System.out.println("  Position " + i + " (value " + nums[i] + "): " + result[i]);
        }
        
        // Let's trace through the algorithm
        System.out.println("\nTracing the algorithm:");
        
        // First pass - left products
        System.out.println("Pass 1 - Left products:");
        int[] left = new int[nums.length];
        left[0] = 1;
        System.out.println("  left[0] = 1 (no elements to left)");
        for (int i = 1; i < nums.length; i++) {
            left[i] = left[i-1] * nums[i-1];
            System.out.println("  left[" + i + "] = left[" + (i-1) + "] * nums[" + (i-1) + "] = " + 
                             left[i-1] + " * " + nums[i-1] + " = " + left[i]);
        }
        
        // Second pass - right products and combine
        System.out.println("\nPass 2 - Right products and combine:");
        int right = 1;
        for (int i = nums.length-1; i >= 0; i--) {
            System.out.println("\n  Position " + i + ":");
            System.out.println("    Current result = left[" + i + "] = " + left[i]);
            System.out.println("    Right product so far = " + right);
            System.out.println("    Final = " + left[i] + " * " + right + " = " + (left[i] * right));
            System.out.println("    Update right product = " + right + " * " + nums[i] + 
                             " = " + (right * nums[i]));
            right = right * nums[i];
        }
    }
}
