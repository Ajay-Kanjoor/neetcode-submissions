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
    private List<TreeNode> ascend;

    public int kthSmallest(TreeNode root, int k) {
        ascend = new LinkedList<>();
        dfs(root);
        if (k > ascend.size()) return -1;
        TreeNode t = ascend.get(k - 1);
        return t.val;
    }

    private void dfs(TreeNode node){
        if (node.left != null) dfs(node.left);
        ascend.add(node);
        if (node.right != null) dfs(node.right);
    }
}
