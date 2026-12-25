class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] count = new int[1];
        int[] ans = new int[1];

        small(root, k, count, ans);

        return ans[0];
    }

    void small(TreeNode root, int k, int[] count, int[] ans) {
        if(root == null) return;

        small(root.left, k, count, ans);

        count[0]++;

        if(count[0] == k) {
            ans[0] = root.val;
            return;
        }

        small(root.right, k, count, ans);
    }
}