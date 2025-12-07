/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no5;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        Komik komik = new Komik("Naruto", "Masashi Kishimoto", 200);
        Games game = new Games("PUBG", "Tencent", 500);

        System.out.println("--- Komik ---");
        System.out.println(komik.getInfoProduk());

        System.out.println("\n--- Game ---");
        System.out.println(game.getInfoProduk());


    }
}
