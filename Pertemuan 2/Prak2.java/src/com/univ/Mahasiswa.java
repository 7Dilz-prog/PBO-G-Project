package com.univ;

public class Mahasiswa {
    private String NPM;
    private String namaDepan;
    private String namaBelakang;

    public Mahasiswa(String NPM, String namaDepan, String namaBelakang){
        this.NPM = NPM;
        this.namaDepan = namaDepan;
        this.namaBelakang = namaBelakang;
    }

    public void belajar(){
        System.out.println("NPM: " + this.NPM);
        System.out.println("Nama Depan:" + this.namaDepan);
        System.out.println("Nama Belakang: " + this.namaBelakang);
        System.out.println("Sedang Belajar");
    }

    public void ujian(){
        System.out.println("NPM: " + this.NPM);
        System.out.println("Nama Depan:" + this.namaDepan);
        System.out.println("Nama Belakang: " + this.namaBelakang);
        System.out.println("Sedang Ujian");
    }
}
