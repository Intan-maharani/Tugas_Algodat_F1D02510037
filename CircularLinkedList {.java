public class CircularLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    // Menambahkan data di akhir list (circular)
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head; // Node pertama menunjuk ke dirinya sendiri
            return;
        }

        Node current = head;
        // Cari node terakhir (yang `next`-nya kembali ke head)
        while (current.next != head) {
            current = current.next;
        }

        current.next = newNode;
        newNode.next = head; // Node baru menunjuk ke head untuk menjaga sifat melingkar
    }

    // Menghapus data berdasarkan nilai
    public void delete(int data) {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }

        Node current = head;
        Node prev = null;

        // Kasus 1: Data yang dihapus berada di head
        if (head.data == data) {
            // Jika hanya ada 1 node di dalam list
            if (head.next == head) {
                head = null;
                return;
            }

            // Jika lebih dari 1 node, cari node terakhir untuk memperbarui ekor lingkaran
            Node last = head;
            while (last.next != head) {
                last = last.next;
            }

            head = head.next;
            last.next = head; // Perbarui pointer ekor ke head yang baru
            return;
        }

        // Kasus 2: Data di tengah atau akhir
        do {
            prev = current;
            current = current.next;
            if (current.data == data) {
                prev.next = current.next;
                return;
            }
        } while (current != head);

        System.out.println("Data tidak ditemukan.");
    }

    // Menampilkan seluruh data secara circular
    public void display() {
        if (head == null) {
            System.out.println("null");
            return;
        }

        Node current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(kembali ke head: " + head.data + ")");
    }

    // Program utama
    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Circular Linked List:");
        list.display();

        list.delete(20);

        System.out.println("Setelah menghapus 20:");
        list.display();
    }
}