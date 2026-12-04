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

    private int ans;

    public int goodNodes(TreeNode root) {
        ans = 0;
        traversal(root, root.val);
        return ans;
    }

    private void traversal(TreeNode root, int maxValue){
        if(root == null){
            return ;
        }
        if(root.val >= maxValue){
            ans++;
        }
        maxValue = Math.max(maxValue, root.val);

        traversal(root.left, maxValue);
        traversal(root.right, maxValue);
    }
}
