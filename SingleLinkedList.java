public class SingleLinkedList {

    // Class Node
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    // Menambahkan data di akhir list
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;    
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // Menghapus data berdasarkan nilai
    public void delete(int data) {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }

        if (head.data == data) {
            head = head.next;
            return;
        }

        Node current = head;

        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }

    // Menampilkan seluruh data
    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Program utama
    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Single Linked List:");
        list.display();

        list.delete(20);

        System.out.println("Setelah menghapus 20:");
        list.display();
    }
}