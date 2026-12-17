package com.example;

import java.util.Scanner;

public class SanPham789 {
    public String tenSP;
    public double giaSP;
    public double giamGia;
    private double thueThuNhap;

    public SanPham789() {
        tenSP = "";
        giaSP = 0;
        giamGia = 0;
    }

    public void sanPham1(String tenSP, double giaSP, int giamGia) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.giamGia = giamGia;
    }

     public void sanPham2(String tenSP, double giaSP) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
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

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    private double getThueThuNhap() {
        return thueThuNhap;
    }

    public void setThueThuNhap(double thueThuNhap) {
        this.thueThuNhap = thueThuNhap;
    }


    public void nhapThongTin() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Nhap ten san pham: ");
        tenSP = scan.nextLine();
        System.out.print("Nhap gia san pham: ");
        giaSP = scan.nextDouble();
        System.out.print("Nhap so luong san pham: ");
        giamGia = scan.nextInt();
    }

    public void xuatThongTin1() {
        System.out.println("Ten san pham 1: " + tenSP);
        System.out.println("Gia san pham 1: " + giaSP);
        System.out.println("So luong san pham 1: " + giamGia);
    }

    public void xuatThongTin2() {
        System.out.println("Ten san pham 2: " + tenSP);
        System.out.println("Gia san pham 2: " + giaSP);
        System.out.println("So luong san pham 2: " + giamGia);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        SanPham789 sp1 = new SanPham789();
        sp1.sanPham1("Ao", 100000, 10);
        SanPham789 sp2 = new SanPham789();
        sp2.sanPham2("Quan", 200000);
        sp1.xuatThongTin1();
        sp2.xuatThongTin2();
    }

}


