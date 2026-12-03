//We know one way that calculating nse element for each element and store that into array . similarly for Previous Smaller element 
//store this into pse

// then calculate maxArea by using (nse -pse -1)*height
// this takes O(5N) tc and O(3N) sc


//Now we have optimize code 
//this take O(2N) tc and O(N) sc



class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int maxArea = 0;
        for (int i = 0; i < n; i++) { // similar code as pse
            while (!st.isEmpty() && heights[st.peek()] > heights[i]) {
                int num = heights[st.pop()];
                int pse = st.isEmpty() ? -1 : st.peek(); //i == nse
                maxArea = Math.max(maxArea, (i - pse - 1) * num);
            }
            st.push(i);
        }
        while (!st.isEmpty()) { // is element left in stack 
            int nse = n; // let assume that last index is nse
            int num = heights[st.pop()];
            int pse = st.isEmpty() ? -1 : st.peek(); // if stack is empty then -1 is pse

            maxArea = Math.max(maxArea, (nse - pse - 1) * num);
        }
        return maxArea;
    }
}
