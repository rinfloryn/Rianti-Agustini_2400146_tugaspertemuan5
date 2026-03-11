package com.mycompany.tugas4_method;

import java.util.Scanner;

public class tugas4no3 {

    // Method untuk menghitung PBB menggunakan algoritma Euclid
    public static int hitungPBB(int a, int b) {
        while (b != 0) {
            int sisa = a % b;
            a = b;
            b = sisa;
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan bilangan pertama (a): ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan kedua (b): ");
        int b = input.nextInt();

        // Memanggil method
        int hasil = hitungPBB(a, b);

        // Output
        System.out.println("PBB dari " + a + " dan " + b + " adalah: " + hasil);
    }
}