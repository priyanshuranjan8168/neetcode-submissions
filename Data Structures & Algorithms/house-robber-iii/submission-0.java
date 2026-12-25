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
    public int rob(TreeNode root) {
      int[] ans=rob1(root);
      return Math.max(ans[0],ans[1]);
    }
    int[] rob1(TreeNode root){
       if(root==null) return new int[]{0,0};
       int[] lh=rob1(root.left);
       int[] rh=rob1(root.right);
       int withroot=root.val+lh[1]+rh[1];
       int withoutroot=Math.max(lh[0],lh[1])+Math.max(rh[0],rh[1]);
       return new int[]{withroot,withoutroot};
    }
}