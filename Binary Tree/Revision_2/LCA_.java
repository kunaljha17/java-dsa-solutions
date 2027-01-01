
//This is naive approach or brutal approach

// in this worst case goes to n sqaure time complexty and Space complexity goes to O(H)
// space use in stack recursive call

// i am thinking for first search if p node found in left subtree and q found in right subtree
// then simpliy return root

// if p found in left and q also in left then call next to search in left subtree

// if p in right subtree and q in right subtree same side of subtre then also call for search in right subtree

class Solution {

    public boolean isNode(TreeNode root, TreeNode n){
        if(root == null) return false;
        if(root == n)return true;

        return isNode(root.left,n) || isNode(root.right,n);
    }
    
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;

        if(root == p || root == q) return root;

         boolean lp = isNode(root.left,p);
         boolean lq = isNode(root.left,q);

         
         boolean rp = isNode(root.right,p);
        
        
         boolean rq = isNode(root.right,q);
        

         if((lp&&rq) ||(rp && lq)){
            return root;
         }

         if(lp && lq ){
            return lowestCommonAncestor(root.left,p,q);
         }

         if(rp && rq){
            return lowestCommonAncestor(root.right,p,q);
         }
        return null;
    }


// optimal approach 

  class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root== null) return null;

        if(root.val == p.val || root.val == q.val){
            return root;
        }

        TreeNode leftNode = lowestCommonAncestor(root.left,p,q);
        TreeNode rightNode = lowestCommonAncestor(root.right, p,q);

        if(leftNode == null){
            return rightNode;
        }

        if(rightNode == null){
            return leftNode;
        }
        return root;
    }
}

  
}
