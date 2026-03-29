package AssignmentFive.Module12;

class Node5 {
    int data;
    Node5 left, right;

    Node5(int value) {
        data = value;
        left = right = null;
    }
}

public class Module12CountNodes {
    Node5 root;

    int countNodes(Node5 node) {
        if (node == null)
            return 0;
        return countNodes(node.left) + countNodes(node.right) + 1;
    }

    public static void main(String[] args) {
        Module12CountNodes tree = new Module12CountNodes();

        tree.root = new Node5(1);
        tree.root.left = new Node5(2);
        tree.root.right = new Node5(3);
        tree.root.left.left = new Node5(4);
        tree.root.left.right = new Node5(5);

        System.out.println(tree.countNodes(tree.root));
    }
}