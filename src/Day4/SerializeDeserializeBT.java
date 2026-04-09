import java.util.*;

public class SerializeDeserializeBT {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    // Serialize
    public static String serialize(Node root) {
        if (root == null)
            return "";

        StringBuilder sb = new StringBuilder();
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();

            if (curr == null) {
                sb.append("null ");
                continue;
            }

            sb.append(curr.val).append(" ");
            q.add(curr.left);
            q.add(curr.right);
        }

        return sb.toString();
    }

    // Deserialize
    public static Node deserialize(String data) {
        if (data.isEmpty())
            return null;

        String[] values = data.split(" ");
        Node root = new Node(Integer.parseInt(values[0]));

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int i = 1;
        while (!q.isEmpty()) {
            Node curr = q.poll();

            if (!values[i].equals("null")) {
                curr.left = new Node(Integer.parseInt(values[i]));
                q.add(curr.left);
            }
            i++;

            if (!values[i].equals("null")) {
                curr.right = new Node(Integer.parseInt(values[i]));
                q.add(curr.right);
            }
            i++;
        }

        return root;
    }
}