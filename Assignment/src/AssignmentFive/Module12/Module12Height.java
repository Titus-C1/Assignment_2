package AssignmentFive.Module12;

class Node4 {
    int data;
    Node4 left, right;

    Node4(int value) {
        data = value;
        left = right = null;
    }
}

public class Module12Height {
    Node4 root;

    int height(Node4 node) {
        if (node == null)
            return -1;
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static void main(String[] args) {
        Module12Height tree = new Module12Height();

        tree.root = new Node4(1);
        tree.root.left = new Node4(2);
        tree.root.right = new Node4(3);
        tree.root.left.left = new Node4(4);
        tree.root.left.right = new Node4(5);

        System.out.println(tree.height(tree.root));
    }
}