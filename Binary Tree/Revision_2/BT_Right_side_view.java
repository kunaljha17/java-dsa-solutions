//Approach is simple .. just doing level order traversal ... when reaching to last node of current level then add that node into 
// a list


class Solution {
    public List<Integer> rightSideView(TreeNode root) {

        if(root == null) return new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        List<Integer> ls = new ArrayList<>();

        q.add(root);
        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0;i<size;i++){
                TreeNode curr = q.remove();

                if(i == size-1){
                    ls.add(curr.val);
                }

                if(curr.left != null){
                    q.add(curr.left);
                }
                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }
        return ls;
    }
}
