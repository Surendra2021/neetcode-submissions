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
    int different = 0;
    public boolean isBalanced(TreeNode root) {
        height(root);
        if(different>1){
            return false;
        } else {
            return true;
        }
    }
    int diff=0;
    public int height(TreeNode node){
        if(node==null){
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        different = Math.max(different,Math.abs(left-right));
        return 1+Math.max(left,right);
    }
}
