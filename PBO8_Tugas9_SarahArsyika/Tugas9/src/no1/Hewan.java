/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no1;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Hewan {
    protected String nama;
    protected String kaki;
    
    public Hewan(String nama, String kaki){
        this.nama = nama;
        this.kaki = kaki;
    }
    
    public void info(){
        System.out.println("- Hewan berkaki " + kaki + " : " + nama);
    }
}
