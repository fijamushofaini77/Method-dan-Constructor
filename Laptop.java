/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas02pbo;

/**
 *
 * @author ASUS
 */
public class Laptop {

    // Atribut
    private String merk;
    private String tipe;
    private int ram;

    // Constructor 1 (default)
    public Laptop() {
        this.merk = "Not Set";
        this.tipe = "Standard";
        this.ram = 0;
    }

    // Constructor 2 (parameter)
    public Laptop(String merk, String tipe, int ram) {
        this.merk = merk;
        this.tipe = tipe;
        this.ram = ram;
    }

    // Method tanpa nilai balik
    public void tampilkanInfo() {
        System.out.println("Laptop: " + merk + " " + tipe + " (" + ram + "GB RAM)");
    }

    // Method dengan nilai balik
    public String kategoriLaptop() {
        if (ram >= 16) {
            return "High Performance";
        } else if (ram >= 8) {
            return "Mid Range";
        } else {
            return "Low End";
        }
    }

    // Setter
    public void setMerk(String merk) {
        this.merk = merk;
    }
}