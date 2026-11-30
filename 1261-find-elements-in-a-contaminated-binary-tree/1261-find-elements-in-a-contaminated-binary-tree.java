/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class FindElements {

    List<Integer> list=new ArrayList<>();
   

    public FindElements(TreeNode root) {
        root.val=0;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();

            while(size>0){
                TreeNode node=q.poll();
                int v=node.val;
                list.add(v);
                if(node.left!=null){
                    node.left.val=2*(v)+1;
                    q.offer(node.left);
                   
                }
                if(node.right!=null){
                    node.right.val=2*(v)+2;
                    q.offer(node.right);
                    
                }

                size--;
            }
        }
    }
    
    public boolean find(int target) {
       return (list.contains(target));
    }
}

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements obj = new FindElements(root);
 * boolean param_1 = obj.find(target);
 */