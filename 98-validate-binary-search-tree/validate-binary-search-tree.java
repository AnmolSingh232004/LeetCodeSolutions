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
    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean isValid(TreeNode root, long minValue, long maxValue) {
        if (root == null)return true;

        if (root.val <= minValue || root.val >= maxValue)return false;

        boolean leftTrue = isValid(root.left, minValue, root.val);
        boolean rightTrue = isValid(root.right, root.val, maxValue);

        return leftTrue && rightTrue;
    }
}

// set a range for each node
// every element left to node smaller ,every to right greater