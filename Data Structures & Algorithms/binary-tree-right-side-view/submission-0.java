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

    Map<Integer, List<Integer>> mp;

    public List<Integer> rightSideView(TreeNode root) {
        mp = new HashMap<>();
        traversal(root, 0);
        List<Integer> ans = new ArrayList<>();
        for(Map.Entry<Integer, List<Integer>> entry : mp.entrySet()){
            List<Integer> subList = entry.getValue();
            ans.add(subList.get(subList.size()-1));
        }
        return ans;
    }

    private void traversal(TreeNode root, int depth){
        if(root == null){
            return;
        }
        if(mp.containsKey(depth)){
            mp.get(depth).add(root.val);
        }else{
            List<Integer> list = new ArrayList<>();
            list.add(root.val);
            mp.put(depth, list);
        }
        depth+=1;
        traversal(root.left, depth);
        traversal(root.right, depth);
    }

}
