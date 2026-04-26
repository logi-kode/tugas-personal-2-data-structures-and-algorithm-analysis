package stackandqueue;

public class Node {
    String kode, nama;
    double total;
    Node next;

    Node(String kode, String nama, double total) {
        this.kode = kode;
        this.nama = nama;
        this.total = total;
        this.next = null;
    }
}
