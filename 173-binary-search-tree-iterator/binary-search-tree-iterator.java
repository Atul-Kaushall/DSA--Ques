import java.util.Stack;

class BSTIterator {
    private Stack<TreeNode> stack = new Stack<>(); 
    public BSTIterator(TreeNode root) {
        pushAllLeft(root);
    } 
    private void pushAllLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    } 
    public int next() {
        TreeNode current = stack.pop(); 
        if (current.right != null) {
            pushAllLeft(current.right);
        }

        return current.val;
    } 
    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
