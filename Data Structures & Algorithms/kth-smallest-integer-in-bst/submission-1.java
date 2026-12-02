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

class Solution {    //dfs
    private List<Integer> ascend;

    public int kthSmallest(TreeNode root, int k) {
        ascend = new LinkedList<>();
        dfs(root);
        return ascend.get(k - 1);
    }

    private void dfs(TreeNode node){
        if (node.left != null) dfs(node.left);
        ascend.add(node.val);
        if (node.right != null) dfs(node.right);
    }
}
