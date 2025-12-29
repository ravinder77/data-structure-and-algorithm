package Trees;

public class SegmentTree {

    static class Node {
        int start, end; // range covered by this node
        int data; // sum of range
        Node left, right; // children

        public Node(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    private final Node root;


    public SegmentTree(int[] arr) {
        root = build(arr, 0, arr.length - 1);
    }

    // Build segment tree
    private Node build(int[] arr, int start, int end) {
        Node node = new Node(start, end);
        if (start == end) {
            node.data = arr[start];
            return node;
        }
        int mid = start +  (end - start) / 2;
        node.left = build(arr, start, mid);
        node.right = build(arr, mid + 1, end);
        node.data = node.left.data + node.right.data;
        return node;
    }

    // public Query
    public int query(int l, int r) {
        return queryHelper(root, l, r);
    }

    private int queryHelper(Node node, int l, int r) {
        // no overlap
        if (node == null || r < node.start || l > node.end) {
            return 0;
        }

        // complete overlap
        if(l <= node.start && r >= node.end) {
            return node.data;
        }

        // Partial Overlap
        int leftSum = queryHelper(node.left, l, r);
        int rightSum = queryHelper(node.right, l, r);

        return leftSum + rightSum;
    }


    // update
    public void update(int index, int value) {
        updateHelper(root, index, value);
    }

    private void updateHelper(Node node, int index, int value) {

        // if leaf node
        if(node.start == node.end) {
            node.data = value;
            return;
        }

        int mid = node.start +  (node.end - node.start) / 2;

        if(index <= mid) {
          updateHelper(node.left, index, value);
        } else {
            updateHelper(node.right, index, value);
        }

        // Recalculate sum while returning
        node.data = node.left.data + node.right.data;

    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        SegmentTree tree = new SegmentTree(arr);
        System.out.println(tree.query(1, 3));

    }


}