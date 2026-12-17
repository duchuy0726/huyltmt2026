package com.example;

public class bai8 {
    private String tenSP;
    private double giaSP;
    private double giamGiaSP;

    public bai8() {
        tenSP = "";
        giaSP = 0;
        giamGiaSP = 0;
    }

    public void sanPham1(String tenSP, double giaSP, double giamGiaSP) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.giamGiaSP = giamGiaSP;
    }

    public void sanPham2(String tenSP, double giaSP) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.giamGiaSP = 0;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getGiaSP() {
        return giaSP;
    }

    public void setGiaSP(double giaSP) {
        this.giaSP = giaSP;
    }

    public double getGiamGiaSP() {
        return giamGiaSP = giamGiaSP;
    }

    public void setGiamGiaSP(double giamGiaSP) {
        this.giamGiaSP = giamGiaSP;
    }

    public void xuatThongTin() {
        System.out.println("Ten sp: " + tenSP);
        System.out.println("Gia sp: " + giaSP);
        System.out.println("Giam gia sp: " + giamGiaSP);
    }


    public static void main(String[] args) {
        bai8 sp1 = new bai8();
        sp1.sanPham1("ao", 100000, 10);
        sp1.xuatThongTin();
    }
}
