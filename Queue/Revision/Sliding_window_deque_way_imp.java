class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int j =0;
        int []ans = new int[n-k+1];
        for(int i =0;i<n;i++){
            if(!dq.isEmpty() && dq.getFirst() <= i-k){
                dq.pollFirst();
            }

            while(!dq.isEmpty() && nums[dq.getLast()]<=nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);

             if(i>=k-1){
               ans[j] = nums[dq.getFirst()];
               j++;
            }
        }  
        return ans;     
    }
}
