import java.util.Scanner;

public class MainKasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue queue = new Queue();
        Stack stack = new Stack();

        int pilih;

        do {
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan Nomor Antrian: ");
                    String k = input.nextLine();
                    System.out.print("Masukkan Nama Pelanggan: ");
                    String n = input.nextLine();
                    System.out.print("Masukkan Total Belanja: ");
                    int t = input.nextInt();

                    queue.enqueue(k, n, t);
                    break;

                case 2:
                    Node dilayani = queue.dequeue();
                    if (dilayani != null) {
                        System.out.println("Melayani Pelanggan: " + dilayani.kode + " (" + dilayani.nama + ")");
                        System.out.println("Transaksi disimpan ke riwayat.");
                        stack.push(dilayani);
                    } else {
                        System.out.println("Antrian kosong!");
                    }
                    break;

                case 3:
                    queue.tampil();
                    break;

                case 4:
                    stack.tampil();
                    break;
            }
        } while (pilih != 5);
    }
}