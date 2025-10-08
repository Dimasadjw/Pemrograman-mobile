package com.dimasadjie.tugasdimas;

public class WaliSongo {
//    private String namaWali;
//    private String deskripsi;
//    private int gambarWali;
    private String nama, nama_latin, jumlah_ayat, tempat_turun, arti, deskripsi;

//    public WaliSongo(String namaWali, String deskripsi, int gambarWali) {
//        this.namaWali = namaWali;
//        this.gambarWali = gambarWali;
//        this.deskripsi = deskripsi;
//    }

    public WaliSongo(String nama, String nama_latin, String jumlah_ayat, String tempat_turun, String arti, String deskripsi) {
        this.nama = nama;
        this.nama_latin = nama_latin;
        this.jumlah_ayat = jumlah_ayat;
        this.tempat_turun = tempat_turun;
        this.arti = arti;
        this.deskripsi = deskripsi;
    }

//    public String getNamaWali() {
//        return namaWali;
//    }
//
//    public int getGambarWali() {
//        return gambarWali;
//    }
//
//    public String getDeskripsi() {
//        return deskripsi;
//    }

    public String getNama(){
        return nama;
    }
    public String getNama_latin(){
        return nama_latin;
    }
    public String getJumlah_ayat(){
        return jumlah_ayat;
    }
    public String getTempat_turun(){
        return tempat_turun;
    }
    public String getArti(){
        return arti;
    }
    public String getDeskripsi(){
        return deskripsi;
    }

}
