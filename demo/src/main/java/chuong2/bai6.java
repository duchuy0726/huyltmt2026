package chuong2;

import java.util.Scanner;

public class bai6 {
    String ten;
    double gia, giamgia;
    Scanner sc = new Scanner(System.in);

    public bai6() {
        ten = "";
        gia = 0;
        giamgia = 0;
    }

    public bai6(String ten, double gia, double giamgia) {
        this.ten = ten;
        this.gia = gia;
        this.giamgia = giamgia;
    }

    public void nhap() {
        System.out.print("Nhap ten san pham: ");
        ten = sc.nextLine();
        System.out.print("Nhap gia san pham: ");
        gia = sc.nextDouble();
        System.out.print("Nhap muc giam gia: ");
        giamgia = sc.nextDouble();
    }

    public double tinhThueNhapKhau() {
        double thueNhapKhau = gia * 0.1;
        return thueNhapKhau;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + ten);
        System.out.println("Gia san pham: " + gia);
        System.out.println("Muc giam gia: " + giamgia);
        System.out.println("Thue nhap khau: " + tinhThueNhapKhau());
    }

    public static void main(String[] args) {
        bai6 sanPham = new bai6("", 0, 0);
        sanPham.nhap();
        sanPham.xuat();
    }
}
