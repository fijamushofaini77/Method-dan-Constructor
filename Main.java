/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas02pbo;

/**
 *
 * @author ASUS
 */
public class Main {

    public static void main(String[] args) {

        // Object dari constructor default
        Laptop laptop1 = new Laptop();

        // Object dari constructor parameter
        Laptop laptop2 = new Laptop("ASUS", "ROG", 16);

        // Menampilkan data
        System.out.println("--- Laptop 1 ---");
        laptop1.tampilkanInfo();
        System.out.println("Kategori: " + laptop1.kategoriLaptop());

        System.out.println("\n--- Laptop 2 ---");
        laptop2.tampilkanInfo();
        System.out.println("Kategori: " + laptop2.kategoriLaptop());
    }
}