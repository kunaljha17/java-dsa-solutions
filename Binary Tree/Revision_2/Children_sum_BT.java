



class Solution {
    
    
    public boolean isSumProperty(Node root) {
        
        if(root == null)return true;
        
        if(root.left == null && root.right == null) return true; // when reaches to leaf node .
        
        int left =  root.left == null?0:root.left.data; // get left child data if null then it shoudl be zero
        int right = root.right == null?0:root.right.data; // get right child data if null then it shoudl be zero
        
        if(left + right != root.data)return false;
        
        return isSumProperty(root.left) && isSumProperty(root.right);
        
        
    }
}
