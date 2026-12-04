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
    TreeNode temp= new TreeNode();
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root==null){
            return false;
        }
        if(issametree(root,subRoot)){
            return true;
        };
        return  isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot);
    }

    public Boolean issametree(TreeNode temproot, TreeNode tempsubRoot){
      if(temproot==null && tempsubRoot==null){
            return true;
        }
        if(temproot==null || tempsubRoot==null){
            return false;
        }
        if(temproot.val!=tempsubRoot.val){
            return false;
        }
        return  issametree(temproot.left,tempsubRoot.left) && issametree(temproot.right,tempsubRoot.right);
    }
}
