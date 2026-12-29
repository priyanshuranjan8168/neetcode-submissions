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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> lst=new ArrayList<Integer>();
        Stack<TreeNode> st=new Stack<TreeNode>();
        while(true){
            if(root!=null){
                st.push(root);
                root=root.left;
            }
            else{
                if(!st.isEmpty()) {
                    root=st.pop();
                    lst.add(root.val);
                    root=root.right;
                }
                else break;
            }
        }
        return lst;
    }
}