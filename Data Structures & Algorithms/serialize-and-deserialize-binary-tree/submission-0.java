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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
       if(root==null) return "";
       Queue<TreeNode> q1=new LinkedList<>();
       StringBuilder res=new StringBuilder();
       q1.offer(root);
       while(!q1.isEmpty()){
         TreeNode node=q1.poll();
         if(node==null){
            res.append("n ");continue;
         }
          res.append(node.val+" ");
         q1.offer(node.left);
         q1.offer(node.right);
       }
       return res.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data=="") return null;
        Queue<TreeNode> q1=new LinkedList<>();
        String[] arr=data.split(" ");
        TreeNode root=new TreeNode(Integer.parseInt(arr[0]));
        q1.offer(root);
        for(int i=1;i<arr.length;i++){
           TreeNode parent=q1.poll();
           if(!arr[i].equals("n")){
            TreeNode left=new TreeNode(Integer.parseInt(arr[i]));
            parent.left=left;
            q1.offer(left);
           }
           if(!arr[++i].equals("n")){
            TreeNode right=new TreeNode(Integer.parseInt(arr[i]));
            parent.right=right;
            q1.offer(right);
           }
        }
        return root;
    }
}
