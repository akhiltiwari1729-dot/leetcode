import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        if (n == 0 || k == 0) {
            return new int[0];
        }

        // ArrayDeque is the concrete class that implements Deque
        Deque<Integer> deq = new ArrayDeque<>();
        int[] result = new int[n - k + 1];
        int resIdx = 0;

        for (int i = 0; i < n; i++) {
            // 1. Remove indices that are out of the current window bounds
            while (!deq.isEmpty() && deq.peekFirst() <= i - k) {
                deq.pollFirst();
            }

            // 2. Remove indices of elements smaller than the current element
            while (!deq.isEmpty() && nums[i] >= nums[deq.peekLast()]) {
                deq.pollLast();
            }

            // 3. Add the current index to the back of the deque
            deq.offerLast(i);

            // 4. Record the maximum for the current window (front of the deque)
            if (i >= k - 1) {
                result[resIdx++] = nums[deq.peekFirst()];
            }
        }

        return result;
    }
}
