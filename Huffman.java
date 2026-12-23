
import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.Map;

public class Huffman {

    // Class Node
    static class Node {
        char karakter;
        int frekuensi;

        Node left;
        Node right;

        Node(char karakter, int frekuensi) {
            this.karakter = karakter;
            this.frekuensi = frekuensi;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    // Membuat Huffman Tree
    public void buatTree(String teks) {

        Map<Character, Integer> frekuensi = new HashMap<>();

        // Menghitung frekuensi karakter
        for (char c : teks.toCharArray()) {
            frekuensi.put(c, frekuensi.getOrDefault(c, 0) + 1);
        }

        // Priority Queue berdasarkan frekuensi terkecil
        PriorityQueue<Node> antrian = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.frekuensi, b.frekuensi)
        );

        // Memasukkan setiap karakter ke antrian
        for (Map.Entry<Character, Integer> entry : frekuensi.entrySet()) {
            antrian.add(new Node(entry.getKey(), entry.getValue()));
        }

        // Menggabungkan dua Node dengan frekuensi terkecil
        while (antrian.size() > 1) {

            Node kiri = antrian.poll();
            Node kanan = antrian.poll();

            Node gabungan = new Node(
                '\0',
                kiri.frekuensi + kanan.frekuensi
            );

            gabungan.left = kiri;
            gabungan.right = kanan;

            antrian.add(gabungan);
        }

        root = antrian.poll();
    }

    // Membuat kode Huffman
    public void buatKode(Node node, String kode,
                         Map<Character, String> hasil) {

        if (node == null) {
            return;
        }

        // Jika Node adalah Leaf
        if (node.left == null && node.right == null) {
            hasil.put(node.karakter,
                      kode.isEmpty() ? "0" : kode);
            return;
        }

        // Kiri = 0
        buatKode(node.left, kode + "0", hasil);

        // Kanan = 1
        buatKode(node.right, kode + "1", hasil);
    }

    // Menampilkan kode Huffman
    public Map<Character, String> tampilkanKode() {

        Map<Character, String> hasil = new HashMap<>();

        buatKode(root, "", hasil);

        System.out.println("\n=== KODE HUFFMAN ===");

        for (Map.Entry<Character, String> entry : hasil.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        return hasil;
    }

    // Encoding
    public String encoding(String teks,
                           Map<Character, String> kode) {

        StringBuilder hasil = new StringBuilder();

        for (char c : teks.toCharArray()) {
            hasil.append(kode.get(c));
        }

        return hasil.toString();
    }

    // Decoding
    public String decoding(String kode) {

        StringBuilder hasil = new StringBuilder();

        Node bantu = root;

        for (char bit : kode.toCharArray()) {

            if (bit == '0') {
                bantu = bantu.left;
            } else if (bit == '1') {
                bantu = bantu.right;
            } else {
                throw new IllegalArgumentException(
                    "Kode hanya boleh berisi 0 dan 1."
                );
            }

            if (bantu == null) {
                throw new IllegalArgumentException(
                    "Kode Huffman tidak valid."
                );
            }

            // Jika mencapai Leaf
            if (bantu.left == null && bantu.right == null) {
                hasil.append(bantu.karakter);
                bantu = root;
            }
        }

        if (bantu != root) {
            throw new IllegalArgumentException(
                "Kode Huffman tidak lengkap."
            );
        }

        return hasil.toString();
    }

    // Main
    public static void main(String[] args) {

        Huffman huffman = new Huffman();

        String teks = "ABRACADABRA";

        System.out.println("Teks awal: " + teks);

        // Membuat Tree
        huffman.buatTree(teks);

        // Menampilkan kode
        Map<Character, String> kode =
            huffman.tampilkanKode();

        // Encoding
        String hasilEncoding =
            huffman.encoding(teks, kode);

        System.out.println("\n=== ENCODING ===");
        System.out.println("Hasil: " + hasilEncoding);

        // Decoding
        String hasilDecoding =
            huffman.decoding(hasilEncoding);

        System.out.println("\n=== DECODING ===");
        System.out.println("Hasil: " + hasilDecoding);
    }
}
