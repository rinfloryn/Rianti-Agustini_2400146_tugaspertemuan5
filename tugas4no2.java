package com.mycompany.tugas4_method;
import java.util.Scanner;

public class tugas4no2 {
    // Method untuk menghitung jumlah bilangan genap
    public static int hitungGenap(int batasAwal, int batasAkhir) {
        int jumlah = 0;

        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) { // mengecek apakah bilangan genap
                jumlah = jumlah + i;
            }
        }
        return jumlah;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        // Memanggil method
        int hasil = hitungGenap(batasAwal, batasAkhir);

        // Output
        System.out.println("Jumlah deret bilangan genap = " + hasil);
    }
}