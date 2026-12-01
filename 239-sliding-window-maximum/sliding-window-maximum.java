class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
       int n=nums.length;
       int[] result = new int[n-k+1];
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for(int i=0;i<k;i++){
            maxHeap.offer(new int[]{nums[i],i});
        }
        result[0]=maxHeap.peek()[0];
        int j=1;
        for(int i=k;i<n;i++){
            while(!maxHeap.isEmpty() && maxHeap.peek()[1]<=(i-k)){
                maxHeap.poll();
            }
            maxHeap.offer(new int[]{nums[i], i});
            result[j]=maxHeap.peek()[0];
            j++;
        }
        return result;
    }
}