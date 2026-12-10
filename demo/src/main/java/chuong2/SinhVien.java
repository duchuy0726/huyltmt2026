package chuong2;

import java.util.Scanner;

public class SinhVien {
    //Khai báo thuộc tính
    String hoTen;
    int maSV;
   
    //Khai báo phương thức Constructor
    public SinhVien(){ // Không tham số
        hoTen = "Le Duc Huy";
        maSV = 501260033;
    }

    //Có tham số
    public SinhVien(int maSV, String hoTen){
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    void hienThi(){
        System.out.println("Ho ten: "+hoTen);
        System.out.println("Ma sinh vien: "+maSV);
    }

    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien();
        sv1.hienThi();
        SinhVien sv2 = new SinhVien(123, "Nguyen Van A");
        sv2.hienThi();
    }
}
