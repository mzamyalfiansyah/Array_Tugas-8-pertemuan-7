import java.util.Scanner;

public class TokoSerbaAda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kodeBarang = new String[10];
        int[] jumlahBeli = new int[10];
        String[] namaBarang = new String[10];
        int[] harga = new int[10];
        int[] jumlahBayar = new int[10];

        System.out.println("TOKO SERBA ADA");
        System.out.println("*******************");
        System.out.print("Masukkan Item Barang : ");
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Data ke " + (i + 1));
            System.out.print("Masukkan Kode : ");
            kodeBarang[i] = input.next();

            System.out.print("Masukkan Jumlah Beli : ");
            jumlahBeli[i] = input.nextInt();

            // Menentukan nama dan harga berdasarkan kode
            switch (kodeBarang[i]) {
                case "a001":
                    namaBarang[i] = "Buku";
                    harga[i] = 3000;
                    break;
                case "a002":
                    namaBarang[i] = "Pensil";
                    harga[i] = 4000;
                    break;
                case "a003":
                    namaBarang[i] = "Pulpen";
                    harga[i] = 5000;
                    break;
                default:
                    namaBarang[i] = "Kode Tidak Dikenal";
                    harga[i] = 0;
                    break;
            }

            jumlahBayar[i] = harga[i] * jumlahBeli[i];
        }

        // Tampilkan hasil
        System.out.println("\nTOKO SERBA ADA");
        System.out.println("*******************");
        System.out.println("No\tKode Barang\tNama Barang\tHarga\tJumlah Beli\tJumlah Bayar");
        System.out.println("==============================================================");

        int totalBayar = 0;
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + "\t" + kodeBarang[i] + "\t\t" + namaBarang[i] + "\t\t" + harga[i] + "\t" + jumlahBeli[i] + "\t\t" + jumlahBayar[i]);
            totalBayar += jumlahBayar[i];
        }

        System.out.println("==============================================================");
        System.out.println("Total Bayar\t\t\t\t\t\t" + totalBayar);
        System.out.println("==============================================================");
    }
}
