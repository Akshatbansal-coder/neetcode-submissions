class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        int a[] = new int[nums.length-k+1];
        for(int i=0;i<k;i++){
            pq.offer(nums[i]);
        }
        for(int i=0; i < nums.length-k+1; i++) {
    a[i] = pq.peek();
    pq.remove(nums[i]);

    if(i+k < nums.length)
        pq.offer(nums[i+k]);
}
    
    return a;
    }


    }
