
public class StackLinkedList {

    // Class Node
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    // Constructor
    public StackLinkedList() {
        top = null;
    }

    // Mengecek apakah stack kosong
    public boolean isEmpty() {
        return top == null;
    }

    // Menambahkan data (Push)
    public void push(int nilai) {
        Node baru = new Node(nilai);

        baru.next = top;
        top = baru;

        System.out.println("Push: " + nilai);
    }

    // Menghapus data teratas (Pop)
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack kosong! Tidak bisa pop.");
            return -1;
        }

        int nilaiKeluar = top.data;
        top = top.next;

        return nilaiKeluar;
    }

    // Melihat data teratas (Peek)
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack kosong!");
            return -1;
        }

        return top.data;
    }

    // Menampilkan isi stack dari bawah ke atas
    private void tampilkanBawahKeAtas(Node node) {
        if (node == null) {
            return;
        }

        tampilkanBawahKeAtas(node.next);
        System.out.print(node.data + " ");
    }

    public void tampilkan() {
        if (isEmpty()) {
            System.out.println("Stack kosong.");
            return;
        }

        System.out.print("Isi stack (bawah ke atas): ");
        tampilkanBawahKeAtas(top);
        System.out.println();
    }

    // Main
    public static void main(String[] args) {
        StackLinkedList stack = new StackLinkedList();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.tampilkan();

        System.out.println("Paling atas (peek): " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());

        stack.tampilkan();
    }
}
