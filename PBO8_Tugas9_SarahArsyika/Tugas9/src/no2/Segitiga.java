/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no2;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Segitiga extends BangunDatar{

    public Segitiga(String alas, String tinggi) {
        super(alas, tinggi);
    }

    public double hitungLuas() {
        double a = Double.parseDouble(alas);
        double t = Double.parseDouble(tinggi);
        return (a * t) / 2;
    }

}
