class pair{
  TreeNode node;
  int idx;
  public pair(TreeNode node ,int idx,){
    this.idx = idx;
    this.node = node;
  }
}

public void Pre_in_post(TreeNode root){
   
        // make three list for preorder , postorder,inorder
        ArrayList<Integer> pre = new ArrayList<>();
        ArrayList<Integer> in = new ArrayList<>();
        ArrayList<Integer> post = new ArrayList<>();
        Stack<Pair> s = new Stack<>();
        s.push(new Pair(root, 1));
        while (!s.empty())
        {
            Pair p = s.peek();
            if (p.second == 1) 
            {
                s.peek().second++;
                pre.add(p.first.data);
                if (p.first.left != null) 
                {
                    s.push(new Pair(p.first.left, 1));
                }
            }
            else if (p.second == 2) {
                s.peek().second++;
                in.add(p.first.data);
                if (p.first.right != null) {
                    s.push(new Pair(p.first.right, 1));
                }
            }
            else {
                post.add(p.first.data);
                s.pop();
            }
        }
