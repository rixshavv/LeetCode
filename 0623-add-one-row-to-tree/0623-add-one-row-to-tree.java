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
class Solution {
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        int dep=0;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);

        if(depth==1){
                 TreeNode newNode=new TreeNode(val);
                 newNode.left=root;
                


            return newNode;
        }

        while(!q.isEmpty()){
            int size=q.size();

            dep++;
            while(size>0){
                TreeNode node=q.poll();

                if(dep==depth-1){
                    TreeNode newlNode=new TreeNode(val);
                    TreeNode newrNode=new TreeNode(val);
                    newlNode.left=node.left;
                    newrNode.right=node.right;

                    node.left=newlNode;
                    node.right=newrNode;

                }
                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right!=null){
                    q.offer(node.right);
                }

                size--;

            }
        }

        return root;
    }
}