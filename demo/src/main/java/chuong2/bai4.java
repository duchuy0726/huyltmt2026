package chuong2;

import java.util.Scanner;

public class bai4 {
    String ten;
    double diemToan, diemHoa;

    

    public bai4(double diemToan, double diemHoa, String ten) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public void diemTB() {
        double diemTB = (diemToan + diemHoa) / 2;
        System.out.println("Diem trung binh cua : " + ten + " la: " + diemTB);
    }
    
    public void xuat(){
        System.out.println("Ten: " + ten);
        System.out.println("Diem Toan: " + diemToan);
        System.out.println("Diem Hoa: " + diemHoa);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();
        System.out.print("Nhap diem Toan: ");
        double diemToan = sc.nextDouble();
        System.out.print("Nhap diem Hoa: ");
        double diemHoa = sc.nextDouble();

        bai4 sinhVien = new bai4(diemToan, diemHoa, ten);
        sinhVien.diemTB();
    }
}
