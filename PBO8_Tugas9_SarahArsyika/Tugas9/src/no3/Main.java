/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no3;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Main {
    public static void main(String[] args) {
        
        HitungKubus k = new HitungKubus();

        k.setSisi(5); // mengatur sisi

        System.out.println("Sisi kubus : " + k.getSisi());
        System.out.println("Volume kubus : " + k.getVolume());
    }
}
