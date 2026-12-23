
public class QueueLinkedList {

    // Class Node
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    // Constructor
    public QueueLinkedList() {
        front = null;
        rear = null;
        size = 0;
    }

    // Mengecek apakah queue kosong
    public boolean isEmpty() {
        return front == null;
    }

    // Menambahkan data (Enqueue)
    public void enqueue(int nilai) {
        Node baru = new Node(nilai);

        if (isEmpty()) {
            front = baru;
            rear = baru;

            // Membentuk circular linked list
            rear.next = front;
        } else {
            rear.next = baru;
            rear = baru;

            // Menghubungkan kembali ke front
            rear.next = front;
        }

        size++;

        System.out.println("Enqueue: " + nilai);
    }

    // Menghapus data paling depan (Dequeue)
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong! Tidak bisa dequeue.");
            return -1;
        }

        int nilaiKeluar = front.data;

        if (front == rear) {
            front = null;
            rear = null;
        } else {
            front = front.next;
            rear.next = front;
        }

        size--;

        return nilaiKeluar;
    }

    // Melihat data paling depan (Peek)
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }

        return front.data;
    }

    // Menampilkan isi queue
    public void tampilkan() {
        if (isEmpty()) {
            System.out.println("Queue kosong.");
            return;
        }

        System.out.print("Isi queue (depan ke belakang): ");

        Node bantu = front;

        do {
            System.out.print(bantu.data + " ");
            bantu = bantu.next;
        } while (bantu != front);

        System.out.println();
    }

    // Main
    public static void main(String[] args) {
        QueueLinkedList queue = new QueueLinkedList();

        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);

        queue.tampilkan();

        System.out.println("Terdepan (peek): " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());

        queue.enqueue(400);

        queue.tampilkan();

        System.out.println("Dequeue: " + queue.dequeue());

        queue.tampilkan();
    }
}
