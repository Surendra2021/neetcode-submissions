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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        TreeNode root = buildBST(preorder,0,preorder.length-1,inorder,
                                    0,inorder.length-1,map);
        return root;
    }

    public TreeNode buildBST(int[] preorder,int prestart,int prelast,int[] inorder,
                                    int instart,int inlast,HashMap<Integer,Integer> map){
        if (prestart > prelast || instart > inlast) return null;                               
        TreeNode root = new TreeNode(preorder[prestart]);

        int inRoot = map.get(root.val);
        int numsleft = inRoot - instart;

        root.left = buildBST(preorder,prestart+1,prestart+numsleft,
                              inorder,instart,inRoot-1,map);
        root.right = buildBST(preorder,prestart+numsleft+1,prelast,
                              inorder,inRoot+1,inlast,map);

        return root;
                                   
                                   
                                   
    }
}
