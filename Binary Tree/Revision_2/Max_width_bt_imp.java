//This i also do by bfs approach . this one is doing by dfs approach.. here 

class Solution {

    int maxWidth = 0; // this for storing width
    List<Integer> first = new ArrayList<>(); // this is for storing first idx of each level node. from most left node

    public void dfs(TreeNode root, int level, int idx) {
        if(root == null) return;

        if(level == first.size()) { // when starting new level add that level idx too
            first.add(idx);
        }
                                      // here calculating each time maxwidth and store it
        maxWidth = Math.max(maxWidth, idx - first.get(level) + 1);

        dfs(root.left, level + 1, 2 * idx + 1); // call dfs for left node
        dfs(root.right, level + 1, 2 * idx + 2); // call dfs for right node
    }

    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;

        dfs(root, 0, 0);

        return maxWidth;
    }
}
