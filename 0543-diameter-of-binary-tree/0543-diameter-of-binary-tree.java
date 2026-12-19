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

    class Info {
        int diam;
        int ht;

        public Info(int diam, int ht){
            this.diam = diam;
            this.ht = ht;
        }
    }
    public Info diameter(TreeNode root) {
        if(root == null) {
            return new Info(0,0);
        }

        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);
        int height = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        int rootPassDiam = leftInfo.ht + rightInfo.ht;
        int notPassDiam = Math.max(leftInfo.diam, rightInfo.diam);

        int maxDiam = Math.max(rootPassDiam, notPassDiam);
        return new Info(maxDiam, height);
    }
    
    public int diameterOfBinaryTree(TreeNode root) {
        return diameter(root).diam;
        
    }
}