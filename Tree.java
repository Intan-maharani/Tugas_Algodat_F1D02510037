
public class Tree {

    // Class Node
    private class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    // Constructor
    public Tree() {
        root = null;
    }

    // Menambahkan data ke dalam Tree
    public void insert(int nilai) {
        root = insertNode(root, nilai);
        System.out.println("Insert: " + nilai);
    }

    private Node insertNode(Node current, int nilai) {

        if (current == null) {
            return new Node(nilai);
        }

        if (nilai < current.data) {
            current.left = insertNode(current.left, nilai);
        } else if (nilai > current.data) {
            current.right = insertNode(current.right, nilai);
        } else {
            System.out.println("Data sudah ada!");
        }

        return current;
    }

    // Mencari data
    public boolean search(int nilai) {
        return searchNode(root, nilai);
    }

    private boolean searchNode(Node current, int nilai) {

        if (current == null) {
            return false;
        }

        if (nilai == current.data) {
            return true;
        }

        if (nilai < current.data) {
            return searchNode(current.left, nilai);
        }

        return searchNode(current.right, nilai);
    }

    // Inorder: Left - Root - Right
    public void inorder() {
        System.out.print("Inorder   : ");
        inorderTraversal(root);
        System.out.println();
    }

    private void inorderTraversal(Node current) {
        if (current != null) {
            inorderTraversal(current.left);
            System.out.print(current.data + " ");
            inorderTraversal(current.right);
        }
    }

    // Preorder: Root - Left - Right
    public void preorder() {
        System.out.print("Preorder  : ");
        preorderTraversal(root);
        System.out.println();
    }

    private void preorderTraversal(Node current) {
        if (current != null) {
            System.out.print(current.data + " ");
            preorderTraversal(current.left);
            preorderTraversal(current.right);
        }
    }

    // Postorder: Left - Right - Root
    public void postorder() {
        System.out.print("Postorder : ");
        postorderTraversal(root);
        System.out.println();
    }

    private void postorderTraversal(Node current) {
        if (current != null) {
            postorderTraversal(current.left);
            postorderTraversal(current.right);
            System.out.print(current.data + " ");
        }
    }

    // Main
    public static void main(String[] args) {

        Tree tree = new Tree();

        // Menambahkan data
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("\n=== HASIL TREE ===");

        // Menampilkan traversal
        tree.inorder();
        tree.preorder();
        tree.postorder();

        // Mencari data
        int cari = 40;

        if (tree.search(cari)) {
            System.out.println("\nData " + cari + " ditemukan!");
        } else {
            System.out.println("\nData " + cari + " tidak ditemukan!");
        }
    }
}
