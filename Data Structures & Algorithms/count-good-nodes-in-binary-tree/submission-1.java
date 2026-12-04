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
    int temp=0;
    int count =0;
    public int goodNodes(TreeNode root) {
      return dfs(root,root.val);

    }

    public int dfs(TreeNode node,int max){
        if(node == null){
            return 0;
        }
        int good=0;
        if(node.val>=max){
            good = 1;
        }
        int newMax = Math.max(node.val,max);
        good = good + dfs(node.left,newMax);
        good = good + dfs(node.right,newMax);
        return good;
    }
}
