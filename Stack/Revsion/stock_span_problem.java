//using stack as Previous greater element . then calculate 
//the push new pair of idx with val 

class StockSpanner {
    
    public class pair{
        int idx;
        int val;
        public pair(int idx,int val){
            this.idx = idx;
            this.val = val;
        }
    }
    Stack<pair> st;
    int idx;
    public StockSpanner() {
        st = new Stack<>();
        idx = -1;
    }
    
    public int next(int price) {
        idx +=1;

        while(!st.isEmpty() && st.peek().val<=price){
            st.pop();
        }
        int ans = st.isEmpty()?idx +1 :idx-st.peek().idx;
        st.push(new pair(idx,price));

        return ans;
    }
}
