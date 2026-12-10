package chuong2;
import java.util.Scanner;

public class bai5 {
    int chieudai, chieurong;
    Scanner sc = new Scanner(System.in);
    public void HCN() {
        chieudai = 0;
        chieurong = 0;
    }

    public void HCN(int chieudai, int chieurong) {
        this.chieudai = chieudai;
        this.chieurong = chieurong;
    }

    public void nhap() {
        System.out.print("Nhap chieu dai: ");
        chieudai = sc.nextInt();
        System.out.print("Nhap chieu rong: ");
        chieurong = sc.nextInt();
    }

    public int tinhDienTich() {
        return chieudai * chieurong;
    }

    public void hinhVuong() {
        if (chieudai == chieurong) {
            System.out.println("Ban vua nhap HV");
        } else {
            System.out.println("Ban vua nhap HCN");
        }
    }

    public static void main(String[] args) {
        bai5 hcn = new bai5();
        hcn.nhap();
        System.out.println("Dien tich hinh chu nhat: " + hcn.tinhDienTich());
        hcn.hinhVuong();
    }
}
