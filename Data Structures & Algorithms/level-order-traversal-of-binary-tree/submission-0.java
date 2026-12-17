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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        
        // root pass
        if (root != null) {
            queue.add(root);
        }

        // While queue still has nodes
        while (!queue.isEmpty()) {
            List<Integer> curLevel = new ArrayList<>();
            int qSize = queue.size(); // Freeze state
            for (int k = 0; k < qSize; k++) {
                TreeNode node = queue.poll();
                curLevel.add(node.val);

                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }

            list.add(curLevel);
        }

        return list;
    }
}
