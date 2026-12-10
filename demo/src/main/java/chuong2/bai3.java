package chuong2;

import java.util.Scanner;

public class bai3 {
    int x,y;
    Scanner scan = new Scanner(System.in);

    public void thamso(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void xuat() {
        System.out.println("Gia tri x: " + x);
        System.out.println("Gia tri y: " + y);
    }

    public void tinhtong() {
        int tong = x + y;
        System.out.println("Tong cua x va y la: " + tong);
    }

    public static void main(String[] args) {
        bai3 b1 = new bai3();
        System.out.print("Nhap gia tri x: ");
        int x = b1.scan.nextInt();
        System.out.print("Nhap gia tri y: ");
        int y = b1.scan.nextInt();

        b1.thamso(x, y);
        b1.xuat();
        b1.tinhtong();
    }
}
