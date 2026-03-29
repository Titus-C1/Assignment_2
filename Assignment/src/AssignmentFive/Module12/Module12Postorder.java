package AssignmentFive.Module12;

class Node3 {
    int data;
    Node3 left, right;

    Node3(int value) {
        data = value;
        left = right = null;
    }
}

public class Module12Postorder {
    Node3 root;

    void postorder(Node3 node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }

    public static void main(String[] args) {
        Module12Postorder tree = new Module12Postorder();

        tree.root = new Node3(1);
        tree.root.left = new Node3(2);
        tree.root.right = new Node3(3);
        tree.root.left.left = new Node3(4);
        tree.root.left.right = new Node3(5);

        tree.postorder(tree.root);
    }
}