package chuong2;

import java.util.Scanner;

public class bai2 {
    String hoTen, cccD;
    Scanner scan = new Scanner(System.in);

    public bai2() {
        hoTen = "";
        cccD = "";
    }

    public void VNID(String hoTen, String cccD) {
        this.hoTen = hoTen;
        this.cccD = cccD;
    }

    void nhap() {
        System.out.print("Nhap ho ten: ");
        this.hoTen = scan.nextLine();
        System.out.print("Nhap so CCCD: ");
        this.cccD = scan.nextLine();
    }

    void xuat() {
        System.out.println("Ho ten: " + this.hoTen);
        System.out.println("So CCCD: " + this.cccD);
    }

    public static void main(String[] args) {
        bai2 b1 = new bai2();
        b1.nhap();
        b1.xuat();
    }
}
