/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no3;

/**
 *
 * @author SARAH ARSYIKA
 */
public class HitungKubus extends Kubus{
    public int getVolume() {
        int s = getSisi();      
        return s * s * s;
    }
}
