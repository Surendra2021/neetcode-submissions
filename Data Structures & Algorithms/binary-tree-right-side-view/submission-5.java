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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        Queue<TreeNode> qu = new LinkedList<>();
        if(root==null){
            return list;
        }
        qu.offer(root);
        while(!qu.isEmpty()){
                int size = qu.size();
                TreeNode rightTemp = null;
                for(int i =0;i<size;i++){
                    TreeNode temp = new TreeNode();
                    temp = qu.poll();
                    rightTemp = temp;
                    if(temp.left!=null){
                        qu.add(temp.left);
                    } 
                    if(temp.right!=null){
                        qu.add(temp.right);
                    } 
                }
                list.add(rightTemp.val); 
        }
        return list;
        
       
    }
}
