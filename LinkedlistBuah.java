class Buah {
    String namaBuah;
    Buah next;

    // Constructor untuk membuat buah baru
    public Buah(String namaBuah) {
        this.namaBuah = namaBuah;
        this.next = null;
    }
}


public class LinkedlistBuah {
    private Buah head; 
    public void tambahBuah(String namaBuah) { // Method untuk menambah buah baru ke akhir list
        Buah buahBaru = new Buah(namaBuah);
        
        if (head == null) { // Jika list masih kosong, jadikan buah baru sebagai head
            head = buahBaru;
        } else {
            Buah current = head; // Jika tidak kosong, cari buah terakhir lalu sambungkan
            while (current.next != null) {
                current = current.next;
            }
            current.next = buahBaru;
        }
        
    }

    
    public void tampilkanBuah() {
        if (head == null) {
            System.out.println("\nDaftar buah saat ini kosong!");
            return;
        }

        System.out.println("\n=== DAFTAR BUAH (Linked List) ===");
        Buah current = head;
        int nomor = 1;
        while (current != null) {
            System.out.println(nomor + ". " + current.namaBuah);
            current = current.next;
            nomor++;
        }
        System.out.println("=================================");
    }

    
    public static void main(String[] args) {
        LinkedlistBuah daftar = new LinkedlistBuah();

        // Menambahkan beberapa buah
        daftar.tambahBuah("Apel");
        daftar.tambahBuah("Mangga");
        daftar.tambahBuah("Pisang");
        daftar.tambahBuah("Jeruk");

        // Menampilkan daftar buah
        daftar.tampilkanBuah();
    }
}