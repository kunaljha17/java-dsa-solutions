// 1. Use BFS to traverse the binary tree level by level.
// 2. Maintain row and col coordinates for every node.
// 3. Root starts at (0, 0).
// 4. Left child: (row + 1, col - 1).
// 5. Right child: (row + 1, col + 1).
// 6. Use TreeMap to automatically sort columns.
// 7. Use an inner TreeMap to sort rows within each column.
// 8. Use PriorityQueue to sort values at the same row and column.
// 9. Data structure: TreeMap<Col, TreeMap<Row, PriorityQueue<Value>>>.
// 10. putIfAbsent() creates a nested data structure only when the key is absent.
// 11. Add node values using .add(node.val).
// 12. PriorityQueue preserves duplicate values and gives the smallest value first.
// 13. Iterate through outer TreeMap for left-to-right column ordering.
// 14. Iterate through inner TreeMap for top-to-bottom row ordering.
// 15. Poll PriorityQueue to collect sorted values into the final answer.

class Solution {

    class info{
        int row;
        int col;
        TreeNode node;
        info(int row,int col,TreeNode node){
            this.row = row;
            this.col = col;
            this.node = node;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue<info> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
            
        q.add(new info(0,0,root));

        while(!q.isEmpty()){
             
                info curr = q.remove();
                  // here no need level order traversal .. bacause we assign row col to node and store it in queue
                map.putIfAbsent(curr.col,new TreeMap<>()); // check does coloumn previously initialize or not
                map.get(curr.col).putIfAbsent(curr.row,new PriorityQueue<>()); //similar checking for row
                map.get(curr.col).get(curr.row).add(curr.node.val); // now col and row both we have so , here simply add value to priorityqueue

                if(curr.node.left != null){
                    q.add(new info(curr.row+1,curr.col-1,curr.node.left));
                }
                if(curr.node.right != null){
                    q.add(new info(curr.row+1,curr.col+1,curr.node.right));
                }
            

        }
        for(int col: map.keySet()){// get col by sorted order
             List<Integer> ls = new ArrayList<>();

             for(int row : map.get(col).keySet()){ // get row by sorted order of specific col
                PriorityQueue<Integer> pq = map.get(col).get(row);// now store values into pq varible of priority queue

                while(!pq.isEmpty()){
                    ls.add(pq.poll());// here add to list data structure
                }
             }
             ans.add(ls); // one row col finish here ...
        }
        return ans;
    }
}
