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
       Queue<TreeNode> q1=new LinkedList<>();
       List<List<Integer>> lst=new LinkedList<>();
       if(root==null) return new LinkedList<>();
       TreeNode dummy=root;
       q1.offer(root);
       while(!q1.isEmpty()){
          int level=q1.size();
          List<Integer> l1=new LinkedList<>();
          for(int i=0;i<level;i++){
            if(q1.peek().left!=null) q1.offer(q1.peek().left);
            if(q1.peek().right!=null) q1.offer(q1.peek().right);
            l1.add(q1.poll().val);
          }
          lst.add(l1);
       }
       List<Integer> l2=new LinkedList<>();
       for(int i=0;i<lst.size();i++){
          List<Integer> l3=lst.get(i);
          l2.add(l3.get(l3.size()-1));
       }
       return l2;

    }
}
