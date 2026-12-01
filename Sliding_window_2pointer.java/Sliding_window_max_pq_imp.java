class Solution {

    class info implements Comparable<info>{
        int idx;
        int val;
        info(int idx,int val){
            this.idx = idx;
            this.val = val;
        }
        @Override
        public int compareTo(info i){
            return i.val - this.val;
        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<info> pq = new PriorityQueue<>();
        int n = nums.length;
        int[] ans = new int[n-k+1];

        for(int i = 0;i<k;i++){
            pq.add(new info(i,nums[i]));
        }

        int i = 0,j =k-1;
        while(j<n){
           
            while(pq.peek().idx < j - k +1){
                pq.remove();
            }
            
            ans[i]=pq.peek().val;
            i++;
            j++;
            if(j<n){
                pq.add(new info(j,nums[j]));
            }
        }
    return ans;
        
    }
}
