/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no2;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        Segitiga s = new Segitiga("10", "5");

        System.out.println("Alas : " + s.alas);
        System.out.println("Tinggi: " + s.tinggi);
        System.out.println("Luas Segitiga = " + s.hitungLuas());
    }
}
