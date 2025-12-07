/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package no5;

/**
 *
 * @author SARAH ARSYIKA
 */
public class Games extends Produk{
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() + "\nWaktu Main: " + waktuMain + " jam";
    }

}
