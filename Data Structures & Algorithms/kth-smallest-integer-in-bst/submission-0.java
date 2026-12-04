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
    public int kthSmallest(TreeNode root, int k) {
        return inorder(root,k);
    }
    int count =0;
    int result = 0;
    public int inorder(TreeNode node, int temp){
        if(node==null){
            return 0;
        }
        inorder(node.left,temp);
        count++;
        if(count==temp){
            result = node.val;
            return result;
        }
        inorder(node.right,temp);
        return result;
    }
}
