package stackandqueue;

import java.util.Scanner;

public class MainKasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue queue = new Queue();
        Stack stack = new Stack();
        int pilih;

        do {
            System.out.println("\n=== SISTEM KASIR ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Kode: ");
                    String kode = input.nextLine();
                    System.out.print("Nama: ");
                    String nama = input.nextLine();
                    System.out.print("Total: ");
                    double total = input.nextDouble();
                    queue.enqueue(kode, nama, total);
                    break;

                case 2:
                    Node dilayani = queue.dequeue();
                    if (dilayani != null) {
                        System.out.println("Melayani " + dilayani.nama);
                        stack.push(dilayani);
                    }
                    break;

                case 3:
                    queue.tampilkan();
                    break;

                case 4:
                    stack.tampilkan();
                    break;
            }
        } while (pilih != 5);
    }
}
