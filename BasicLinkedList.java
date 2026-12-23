public class BasicLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node pertama dalam linked list
    Node head = null;

    // Menambahkan data di akhir 
    public void insert(int data) {
        Node nodeBaru = new Node(data);

        if (head == null) {
            head = nodeBaru;
        } else {
            Node sekarang = head;

            while (sekarang.next != null) {
                sekarang = sekarang.next;
            }

            sekarang.next = nodeBaru;
        }

        System.out.println(data + " berhasil ditambahkan.");
    }

    // Menampilkan seluruh data
    public void display() {
        if (head == null) {
            System.out.println("Linked list kosong.");
            return;
        }

        Node sekarang = head;

        System.out.print("Isi linked list: ");

        while (sekarang != null) {
            System.out.print(sekarang.data + " -> ");
            sekarang = sekarang.next;
        }

        System.out.println("null");
    }

    // Menghapus data berdasarkan nilai
    public void delete(int data) {
        if (head == null) {
            System.out.println("Linked list kosong.");
            return;
        }

        // Jika data berada di node pertama
        if (head.data == data) {
            head = head.next;
            System.out.println(data + " berhasil dihapus.");
            return;
        }

        Node sekarang = head;

        
        while (sekarang.next != null
                && sekarang.next.data != data) {
            sekarang = sekarang.next;
        }

        if (sekarang.next != null) {
            sekarang.next = sekarang.next.next;
            System.out.println(data + " berhasil dihapus.");
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }

    
    public static void main(String[] args) {
        BasicLinkedList list = new BasicLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.display();

        list.delete(20);

        list.display();
    }
}