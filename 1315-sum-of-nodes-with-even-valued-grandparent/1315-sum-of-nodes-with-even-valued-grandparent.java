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
    public int sumEvenGrandparent(TreeNode root) {
        int sum=0;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();

            while(size>0){
                TreeNode node=q.poll();
                if(node.val%2==0){
                    if(node.left!=null && node.left.left!=null){
                        sum+=node.left.left.val;
                    }
                    if(node.left!=null && node.left.right!=null){
                        sum+=node.left.right.val;
                    }
                    if(node.right!=null && node.right.left!=null){
                        sum+=node.right.left.val;
                    }
                    if(node.right!=null && node.right.right!=null){
                        sum+=node.right.right.val;
                    }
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

        return sum;
    }
}