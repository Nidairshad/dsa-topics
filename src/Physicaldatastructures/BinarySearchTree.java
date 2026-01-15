package Physicaldatastructures;

// node of binary search tree
class NodeTree {
    int data;
    NodeTree left;
    NodeTree right;

    NodeTree(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BinarySearchTree {

    NodeTree root;

    // check if tree is empty
    boolean isEmpty() {
        return root == null;
    }

    // inorder traversal: left root right
    void inOrder(NodeTree root) {
        if (root == null) return;

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    // preorder traversal: root left right
    void preOrder(NodeTree root) {
        if (root == null) return;

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // postorder traversal: left right root
    void postOrder(NodeTree root) {
        if (root == null) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    // insert a node in bst
    NodeTree insertNode(NodeTree root, int val) {
        if (root == null) {
            return new NodeTree(val);
        }

        if (val < root.data)
            root.left = insertNode(root.left, val);
        else
            root.right = insertNode(root.right, val);

        return root;
    }

    // search a key in bst
    boolean search(NodeTree root, int key) {
        if (root == null) return false;

        if (root.data == key) return true;

        if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    // find minimum value
    int findMin(NodeTree root) {
        if (root == null) return -1;

        while (root.left != null) {
            root = root.left;
        }
        return root.data;
    }

    // find maximum value
    int findMax(NodeTree root) {
        if (root == null) return -1;

        while (root.right != null) {
            root = root.right;
        }
        return root.data;
    }

    // delete a node from bst
    NodeTree delete(NodeTree root, int key) {
        if (root == null) return null;

        if (key < root.data) {
            root.left = delete(root.left, key);
        }
        else if (key > root.data) {
            root.right = delete(root.right, key);
        }
        else {
            // case 1: leaf node
            if (root.left == null && root.right == null)
                return null;

            // case 2: one child
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;

            // case 3: two children
            int successor = findMin(root.right);
            root.data = successor;
            root.right = delete(root.right, successor);
        }
        return root;
    }

    // main method for testing
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        bst.root = bst.insertNode(bst.root, 50);
        bst.insertNode(bst.root, 30);
        bst.insertNode(bst.root, 70);
        bst.insertNode(bst.root, 20);
        bst.insertNode(bst.root, 40);
        bst.insertNode(bst.root, 60);
        bst.insertNode(bst.root, 80);

        System.out.print("inorder: ");
        bst.inOrder(bst.root);

        System.out.println();
        System.out.print("preorder: ");
        bst.preOrder(bst.root);

        System.out.println();
        System.out.print("postorder: ");
        bst.postOrder(bst.root);

        System.out.println();
        System.out.println("min value: " + bst.findMin(bst.root));
        System.out.println("max value: " + bst.findMax(bst.root));

        bst.root = bst.delete(bst.root, 50);
        System.out.print("after deletion: ");
        bst.inOrder(bst.root);
    }
}
