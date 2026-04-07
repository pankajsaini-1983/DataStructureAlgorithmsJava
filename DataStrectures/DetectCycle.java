public class DetectCycle {
    
    // Floyd's Cycle Detection Algorithm
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        
        ListNode slow = head;
        ListNode fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;          // Move slow by 1
            fast = fast.next.next;     // Move fast by 2
            
            if (slow == fast) {
                return true;  // Cycle detected
            }
        }
        
        return false;  // Fast reached null, no cycle
    }
    
    // Extended version: Also find where cycle begins
    public ListNode detectCycleStart(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        
        // Step 1: Detect if cycle exists
        ListNode slow = head;
        ListNode fast = head;
        boolean hasCycle = false;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            
            if (slow == fast) {
                hasCycle = true;
                break;
            }
        }
        
        if (!hasCycle) {
            return null;
        }
        
        // Step 2: Find start of cycle
        // Reset slow to head, keep fast at meeting point
        // Move both one step at a time, they'll meet at cycle start
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        
        return slow;  // Start of cycle
    }
    
    // Helper to create a linked list with cycle
    public static ListNode createListWithCycle(int[] values, int cycleIndex) {
        if (values.length == 0) return null;
        
        ListNode[] nodes = new ListNode[values.length];
        
        // Create all nodes
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
        }
        
        // Connect nodes
        for (int i = 0; i < values.length - 1; i++) {
            nodes[i].next = nodes[i + 1];
        }
        
        // Create cycle if specified
        if (cycleIndex >= 0 && cycleIndex < values.length) {
            nodes[values.length - 1].next = nodes[cycleIndex];
        }
        
        return nodes[0];
    }
    
    // Example usage
    public static void main(String[] args) {
        DetectCycle solution = new DetectCycle();
        
        // Test 1: List with cycle
        ListNode head1 = createListWithCycle(new int[]{1, 2, 3, 4, 5}, 2);
        boolean hasCycle1 = solution.hasCycle(head1);
        System.out.println("List [1→2→3→4→5→back to 3] has cycle: " + hasCycle1);
        
        if (hasCycle1) {
            ListNode cycleStart1 = solution.detectCycleStart(head1);
            System.out.println("Cycle starts at node with value: " + cycleStart1.val);
        }
        
        // Test 2: List without cycle
        ListNode head2 = createListWithCycle(new int[]{1, 2, 3, 4, 5, 6}, -1);
        boolean hasCycle2 = solution.hasCycle(head2);
        System.out.println("\nList [1→2→3→4→5→null] has cycle: " + hasCycle2);
        
        // Trace through the algorithm
        System.out.println("\nTracing Floyd's Algorithm on list with cycle 1→2→3→4→5→6->back... to 3:");
        
        ListNode traceHead = createListWithCycle(new int[]{1, 2, 3, 4, 5}, 2);
        ListNode slow = traceHead;
        ListNode fast = traceHead;
        
        System.out.println("Initial: slow at 1, fast at 1");
        
        int step = 1;
        while (fast != null && fast.next != null) {
            System.out.println("\nStep " + step + ":");
            
            // Move pointers
            slow = slow.next;
            fast = fast.next.next;
            
            System.out.println("  Move slow by 1: now at " + slow.val);
            System.out.println("  Move fast by 2: now at " + (fast != null ? fast.val : "null"));
            
            if (slow == fast) {
                System.out.println("  Slow == Fast! Cycle detected at node " + slow.val);
                break;
            }
            
            step++;
            
            // Safety break for demo
            if (step > 10) {
                System.out.println("  Too many steps, breaking for demo");
                break;
            }
        }
        
        // Demonstrate finding cycle start
        System.out.println("\nFinding where cycle starts:");
        System.out.println("After detecting cycle, reset slow to head");
        slow = traceHead;
        System.out.println("Slow reset to head: value " + slow.val);
        System.out.println("Fast stays at meeting point: value " + fast.val);
        
        step = 1;
        while (slow != fast) {
            System.out.println("\nStep " + step + ":");
            slow = slow.next;
            fast = fast.next;
            System.out.println("  Move both by 1");
            System.out.println("  Slow now at: " + slow.val);
            System.out.println("  Fast now at: " + fast.val);
            step++;
        }
        
        System.out.println("\nThey meet at node with value " + slow.val + " - this is cycle start!");
    }
}


class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}
