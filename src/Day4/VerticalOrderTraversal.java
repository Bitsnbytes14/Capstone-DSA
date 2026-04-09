import java.util.*;

public class VerticalOrderTraversal {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    static class Pair {
        Node node;
        int col;

        Pair(Node n, int c) {
            node = n;
            col = c;
        }
    }

    public static List<List<Integer>> verticalOrder(Node root) {
        Map<Integer, List<Integer>> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {
            Pair p = q.poll();

            map.putIfAbsent(p.col, new ArrayList<>());
            map.get(p.col).add(p.node.val);

            if (p.node.left != null)
                q.add(new Pair(p.node.left, p.col - 1));

            if (p.node.right != null)
                q.add(new Pair(p.node.right, p.col + 1));
        }

        return new ArrayList<>(map.values());
    }
}