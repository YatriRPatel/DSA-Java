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
    private Map<Integer, TreeNode> rootMap = new HashMap<>();
    private Set<Integer> leaves = new HashSet<>();
    public TreeNode canMerge(List<TreeNode> trees) {
        for (TreeNode tree : trees) {
            rootMap.put(tree.val, tree);
            if (tree.left != null) {
                leaves.add(tree.left.val);
            }
            if (tree.right != null) {
                leaves.add(tree.right.val);
            }
        }

        TreeNode root = null;
        for (TreeNode tree : trees) {
            if (!leaves.contains(tree.val)) {
                if (root != null) {
                    return null;
                }
                root = tree;
            }
        }

        if (root == null) {
            return null;
        }

        rootMap.remove(root.val);
        if (!mergeAndValidate(root, Integer.MIN_VALUE, Integer.MAX_VALUE)) {
            return null;
        }

        return rootMap.isEmpty() ? root : null;
    }

    private boolean mergeAndValidate(TreeNode node, int min, int max) {
        if (node == null) {
            return true;
        }
        if (node.val <= min || node.val >= max) {
            return false;
        }

        if (node.left == null && node.right == null && rootMap.containsKey(node.val)) {
            TreeNode target = rootMap.remove(node.val);
            node.left = target.left;
            node.right = target.right;
        }

        return mergeAndValidate(node.left, min, node.val) 
            && mergeAndValidate(node.right, node.val, max);
    }
}