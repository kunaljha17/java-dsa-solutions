// Here i have to make list of nodes there at k distance from target node, 
//So main strategy is that , as we know node can only traverse in downward not upward .. So i have to firat map each node parent 
// I use hashMap to map each node there respective parent node

//when , this map is completed then i have way to go upward through parent node ..

// Here i  am using level order traversal , in both in mapping and finding..

// make one counter var , this count break the loop when count equal to 'k'

//in queue i add left child, right child and parent .. also make sure that visited node  not visit again. So for this . i make one Set<TreeNode> data structure to 
// track on node ... which is visited previouly store that node into that...



class Solution {

    public void buildParentTrack( TreeNode root, Map<TreeNode, TreeNode> parentTrack){ // function for build parent track map

        Queue<TreeNode> nodesQueue = new LinkedList<>();
        nodesQueue.offer(root);
        parentTrack.put(root, null);
        while (!nodesQueue.isEmpty()) {
            TreeNode node =  nodesQueue.poll();

            if (node.left != null) {
                parentTrack.put( node.left, node ); // here i put child node as key and val is parent node
                nodesQueue.offer( node.left);
            }

            if (node.right != null) {
                parentTrack.put( node.right,node ); // similar for right child
                nodesQueue.offer(node.right);
            }
        }
    }


    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> answer = new ArrayList<>(); // this for final ans list

        if (root == null) return answer; // this is when root is null

        Map<TreeNode, TreeNode> parentTrack = new HashMap<>(); //HashMap data structure initialize for parenttrack
           
        buildParentTrack(root,parentTrack); // call function
 
        Queue<TreeNode> nodesQueue = new LinkedList<>(); // use in level or bfs order traversal
        nodesQueue.offer(target);

        Set<TreeNode> visited =  new HashSet<>();
        visited.add(target);

        int currLevel = 0;
        while (!nodesQueue.isEmpty()) {
            if (currLevel == k) break;

            int levelSize =  nodesQueue.size();
            for (int i = 0; i < levelSize; i++) {
                
                TreeNode node =  nodesQueue.poll();
                if (node.left != null && !visited.contains(node.left))  { // check condition for add to queue
                    visited.add(node.left);
                    nodesQueue.offer(node.left);
                }

                if ( node.right != null && !visited.contains(node.right)){ //similar for right
                    visited.add(node.right);
                    nodesQueue.offer(node.right);
                }

                TreeNode parent =   parentTrack.get(node); // get parent node then check condition for add to queue
                if ( parent != null &&  !visited.contains(parent)) { 
                    visited.add(parent);
                    nodesQueue.offer(parent);
                }
            }
            currLevel++; //this is count variable
        }

        while (!nodesQueue.isEmpty()) {
            answer.add(nodesQueue.poll().val );
        }
        return answer;
    }
}
