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
    public boolean isBalanced(TreeNode root) {
       int[] diff=new int[1];
       balanced(root,diff); 
       if(diff[0]==2) return false;
       return true;
    }
    int balanced(TreeNode root,int[] diff){
        if(root==null) return 0;
        int lh=balanced(root.left,diff);
        int rh=balanced(root.right,diff);
        if(Math.abs(lh-rh)>1) diff[0]=2;
        return 1+Math.max(lh,rh);
    }

}
