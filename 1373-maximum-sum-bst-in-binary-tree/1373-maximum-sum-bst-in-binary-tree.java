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
    int ans = 0;
    public int maxSumBST(TreeNode root) {
        helper(root);
        return ans;
    }

    private int[] helper(TreeNode root) {
        if (root == null) {
            return new int[]{1, Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }

        int[] left = helper(root.left);
        int[] right = helper(root.right);

        if (left[0] == 1 && right[0] == 1 && left[2] < root.val && root.val < right[1]) {
            int currSum = left[3] + root.val + right[3];
            ans = Math.max(ans, currSum);
            int min = Math.min(root.val, left[1]);
            int max = Math.max(root.val, right[2]);
            return new int[]{1, min, max, currSum};
        }

        return new int[]{0, 0, 0, 0};
    }
}