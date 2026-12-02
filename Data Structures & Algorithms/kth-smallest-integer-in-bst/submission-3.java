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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> ascend = new ArrayList<>();
        dfs(root, ascend);
        Collections.sort(ascend);
        return ascend.get(k - 1);
    }

    private void dfs(TreeNode node, List<Integer> arr){
        if (node == null) return;
        arr.add(node.val);
        dfs(node.left, arr);
        dfs(node.right, arr);
    }
}
