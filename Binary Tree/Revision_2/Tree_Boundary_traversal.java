/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */


// Approach : here i have to makee ArrayList containing left Boundary, leaf Boundary , right Boundary 

// So i make each boundary seperate function to add to list seperately
class Solution {
    
    public void leftBound(Node root, ArrayList<Integer> ls){
        if(root == null )return;
        if(root.left == null && root.right == null)return;
        
        ls.add(root.data);
        if(root.left == null)leftBound(root.right,ls);
        else leftBound(root.left,ls);
    }
    public void leafBound(Node root, ArrayList<Integer> ls){
        if(root == null )return;
        if(root.left == null && root.right == null){
            ls.add(root.data);
            return;
        }
        
        leafBound(root.left,ls);
        leafBound(root.right,ls);
    }
    public void rightBound(Node root, ArrayList<Integer> ls){
        if(root == null )return;
        if(root.left == null && root.right == null)return;
        
        if(root.right == null) rightBound(root.left,ls);
        else rightBound(root.right,ls);
        ls.add(root.data);
    }
    
    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> ls = new ArrayList<>();
        
        if(root == null ) return ls;
        
        ls.add(root.data);
        
        if (root.left == null && root.right == null)
            return ls;
        
        leftBound(root.left,ls);
        
        leafBound(root,ls);
        rightBound(root.right,ls);
        
        return ls;
        
    }
}
