package com.example;

public class SinhVien10 {
    private String maSV;
    private String hoTenSV;
    private int tuoiSV;
    private double diemTB;

    public SinhVien10() {
        maSV = "";
        hoTenSV = "";
        tuoiSV = 0;
        diemTB = 0;
    }

    public void SinhVien(String maSV, String hoTenSV, int tuoiSV, double diemTB) {
        this.maSV = maSV;
        this.hoTenSV = hoTenSV;
        this.tuoiSV = tuoiSV;
        this.diemTB = diemTB;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTenSV;
    }

    public void setHoTen(String hoTenSV) {
        this.hoTenSV = hoTenSV;
    }

    public int getTuoiSV() {
        return tuoiSV;
    }

    public void setTuoiSV(double tuoiSV) {
        if (tuoiSV >= 18 && tuoiSV == 100) {
            System.out.println("Tuoi phu hop");
        }
        else {
            System.out.println("Tuoi khong phu hop");
        }
    }

    public double getDiemTB() {
        return diemTB = diemTB;
    }

    public void setDiemTB(double diemTB) {
        if ( diemTB >= 0 && diemTB <= 10) {
            System.out.println("Duoc xet hoc luc");
        }
            if ( diemTB >= 8 && diemTB <= 10) {
                System.out.println("Hoc luc gioi");
            } 
            else if ( diemTB <= 8 && diemTB >= 7) {
                System.out.println("Hoc sinh kha");
            }
            else if ( diemTB <= 7 && diemTB >= 5) {
                System.out.println("Hoc luc trung binh");
            }
            else System.out.println("Hoc luc yeu");
        }
    
    public static void main(String[] args) {
        SinhVien10 hl = new SinhVien10();
        hl.setTuoiSV(18);
        hl.setDiemTB(8);
    }
}
