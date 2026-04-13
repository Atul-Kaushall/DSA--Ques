class Solution {
    List<Integer> list = new ArrayList<>();

    public TreeNode balanceBST(TreeNode root) {
        inorder(root);
        return buildBalanced(0, list.size() - 1);
    }
    private void inorder(TreeNode root) {
        if (root == null) return;

        inorder(root.left);
        list.add(root.val);
        inorder(root.right);
    }
    private TreeNode buildBalanced(int start, int end) {
        if (start > end) return null;

        int mid = (start + end) / 2;

        TreeNode node = new TreeNode(list.get(mid));

        node.left = buildBalanced(start, mid - 1);
        node.right = buildBalanced(mid + 1, end);

        return node;
    }
}
