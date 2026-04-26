package book;

class LinkedList {
    Node head;

    void tambahBuku(String kode, String judul, String penulis) {
        Node baru = new Node(kode, judul, penulis);

        if (head == null) {
            head = baru;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = baru;
        }
        System.out.println("Data berhasil ditambahkan!");
    }

    void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
        System.out.println("Data terakhir berhasil dihapus.");
    }

    void cariBuku(String kode) {
        Node temp = head;
        while (temp != null) {
            if (temp.kode.equals(kode)) {
                System.out.println("Buku ditemukan:");
                System.out.println("Kode: " + temp.kode);
                System.out.println("Judul: " + temp.judul);
                System.out.println("Penulis: " + temp.penulis);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Buku tidak ditemukan.");
    }

    void tampilkan() {
        Node temp = head;
        int count = 0;

        System.out.println("Daftar Buku:");
        while (temp != null) {
            System.out.println("Kode: " + temp.kode +
                    " | Judul: " + temp.judul +
                    " | Penulis: " + temp.penulis);
            temp = temp.next;
            count++;
        }
        System.out.println("Total Buku: " + count);
    }
}
