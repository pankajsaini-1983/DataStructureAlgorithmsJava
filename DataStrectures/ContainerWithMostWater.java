public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        
        while (left < right) {
            // Calculate current area
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int currentArea = width * minHeight;
            
            // Update max area if current is better
            if (currentArea > maxArea) {
                maxArea = currentArea;
            }
            
            // Move the pointer pointing to the shorter wall
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        return maxArea;
    }
    
    // Extended version that also tracks which walls give max area
    public int maxAreaWithIndices(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        int bestLeft = 0, bestRight = 0;
        
        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int currentArea = width * minHeight;
            
            if (currentArea > maxArea) {
                maxArea = currentArea;
                bestLeft = left;
                bestRight = right;
            }
            
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        
        System.out.println("Maximum area: " + maxArea);
        System.out.println("Between walls at positions " + bestLeft + " (height " + 
                         height[bestLeft] + ") and " + bestRight + " (height " + 
                         height[bestRight] + ")");
        
        return maxArea;
    }
    
    // Example usage
    public static void main(String[] args) {
        ContainerWithMostWater solution = new ContainerWithMostWater();
        
        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        
        int maxArea = solution.maxArea(height);
        System.out.println("Maximum water container area: " + maxArea);
        
        System.out.println("\nWith indices:");
        solution.maxAreaWithIndices(height);
        
        // Trace through the algorithm
        System.out.println("\nTracing the algorithm:");
        int left = 0, right = height.length - 1;
        int maxAreaTrace = 0;
        
        System.out.println("Initial: left=" + left + " (height " + height[left] + 
                         "), right=" + right + " (height " + height[right] + ")");
        
        int step = 1;
        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int area = width * minHeight;
            
            System.out.println("\nStep " + step + ":");
            System.out.println("  Left wall at " + left + " (height " + height[left] + ")");
            System.out.println("  Right wall at " + right + " (height " + height[right] + ")");
            System.out.println("  Width = " + right + " - " + left + " = " + width);
            System.out.println("  Min height = min(" + height[left] + ", " + height[right] + ") = " + minHeight);
            System.out.println("  Area = " + width + " * " + minHeight + " = " + area);
            
            if (area > maxAreaTrace) {
                maxAreaTrace = area;
                System.out.println("  New maximum area!");
            }
            
            // Decide which pointer to move
            if (height[left] < height[right]) {
                System.out.println("  Left wall is shorter (" + height[left] + " < " + 
                                 height[right] + "), moving left pointer inward");
                left++;
            } else {
                System.out.println("  Right wall is shorter or equal, moving right pointer inward");
                right--;
            }
            
            step++;
        }
        
        System.out.println("\nFinal maximum area: " + maxAreaTrace);
    }
}

// int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
// int leftPos = 0, rightPos = height.length, maxArea = 0;
// while (leftPos < rightPos) {
// int area = height[leftPos] * (rightPos - leftPos);
// if (maxArea < area) {
//     maxArea = area;
//     System.out.println("Max Area is : " + maxArea + " leftPos:" + leftPos + "rightPos:" + (rightPos - 1));
// }
// leftPos++;
// rightPos--;
// }

// int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
// int leftPos = 0, rigthPos = height.length - 1, maxArea = 0;
// while (leftPos < rigthPos) {
// int minHeight = Math.min(height[leftPos], height[rigthPos]);
// int area = minHeight * (rigthPos - leftPos);
// if (maxArea < area) {
// maxArea = area;
// }
// if (minHeight >= height[leftPos]) {
// leftPos++;
// } else {
// rigthPos--;
// }
// System.out.println("maxArea:" + maxArea + " minHeight:" + minHeight + 
//     "height[leftPos] : " + height[leftPos]);
// }