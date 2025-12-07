/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no1;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
     
        System.out.println("Macam-macam hewan:");
        System.out.println("- Hewan berkaki dua");
        System.out.println("- Hewan berkaki enam");
        System.out.println("- Hewan berkaki empat");
        System.out.println("- Hewan berkaki delapan\n");

        System.out.println("Contoh hewan:");

        new Jenis.KakiDua("kanguru, " + "ayam, " + " bebek, " + "dll").info();

        new Jenis.KakiEnam("capung, " + "nyamuk, " + "kupu-kupu, " + "dll").info();
        
        new Jenis.KakiEmpat("kucing, " + "anjing, " + "kuda, " + "dll").info();

        new Jenis.KakiDelapan("kepiting, " + "belalang, " + "laba-laba, " + "dll").info();

    }
}
