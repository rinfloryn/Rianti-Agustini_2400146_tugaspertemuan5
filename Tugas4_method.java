package com.mycompany.tugas4_method;

import java.util.Scanner;

public class Tugas4_method {

    // Method untuk menampilkan teks sebanyak N kali
    public static void ulangiTeks(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(i + ". Saya senang belajar bahasa Java");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan jumlah perulangan (N): ");
        int N = input.nextInt();

        // Memanggil method
        ulangiTeks(N);
    }
}