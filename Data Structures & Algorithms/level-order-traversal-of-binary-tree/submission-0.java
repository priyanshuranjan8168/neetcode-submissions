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
    public List<List<Integer>> levelOrder(TreeNode root) {
      Queue<TreeNode> q1=new LinkedList<>();
      List<List<Integer>> wrapped=new LinkedList<>();
      if(root==null) return wrapped;
      q1.offer(root);
      while(!q1.isEmpty()){
        int num=q1.size();
        List<Integer> lst=new LinkedList<>();
        for(int i=0;i<num;i++){
            if(q1.peek().left!=null) q1.offer(q1.peek().left);
            if(q1.peek().right!=null) q1.offer(q1.peek().right);
            lst.add(q1.poll().val);
        }
        wrapped.add(lst);
      }
      return wrapped;
    }
}
