public class DoubleLinkedList {

    // Class Node dengan tambahan pointer 'prev'
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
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
        newNode.prev = current; // Hubungkan node baru kembali ke node sebelumnya
    }

    // Menghapus data berdasarkan nilai
    public void delete(int data) {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }

        // Jika data yang dihapus ada di head
        if (head.data == data) {
            head = head.next;
            if (head != null) {
                head.prev = null; // Putuskan pointer prev dari head baru
            }
            return;
        }

        Node current = head;
        while (current != null && current.data != data) {
            current = current.next;
        }

        if (current != null) {
            // Jika node yang dihapus berada di tengah atau akhir
            if (current.next != null) {
                current.next.prev = current.prev;
            }
            current.prev.next = current.next;
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }

    // Menampilkan seluruh data dari depan ke belakang
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Program utama
    public static void main(String[] args) {
        DoubleLinkedList list = new DoubleLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Double Linked List:");
        list.display();

        list.delete(30);

        System.out.println("Setelah menghapus 30:");
        list.display();
    }
}