// In this just use simple level order traversal 
// 


class Solution {
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);
        int ans = root.val;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0;i<size;i++){
                TreeNode curr = q.remove();
                if(i==0) ans = curr.val; // Store every level first element;

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right); 
            }
        }
        return ans;
    }
}
