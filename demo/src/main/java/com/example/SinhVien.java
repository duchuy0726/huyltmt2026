package com.example;

public class SinhVien {
    //B1: Khai bao thuoc tinh
    private String hoTen;
    private double Diem;
    
    //B2: Tao ham tam
    public SinhVien(){ // Ham tao khong tham so
        hoTen = "";
        Diem = 0;
    }

    //Ham tao co tham so
    public SinhVien(String hoTen, double diem) {
        this.hoTen = hoTen;
        Diem = diem;
    }

    //B3: Tao getter va setter
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setDiem(double diem) {
        Diem = diem;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiem() {
        return Diem;
    }

    public void setDiem1(double diem) {
        if (diem < 0 || diem > 10) {
            System.out.println("Diem khong hop le. Vui long nhap lai.");
        } else {
            Diem = diem;
        }
    }
    
    public static void main(String[] args) {
        //Tao doi tuong
        SinhVien sv = new SinhVien();
        sv.setDiem1(11);
        System.out.println(sv.getDiem());
    }
}
