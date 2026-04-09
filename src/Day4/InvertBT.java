public class InvertBT {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node invert(Node root) {
        if (root == null)
            return null;

        Node left = invert(root.left);
        Node right = invert(root.right);

        root.left = right;
        root.right = left;

        return root;
    }
}