package chuong2;

public class bai1 {
    int x, y;

    public bai1() {
        x = 0;
        y = 0;
    }

    public void thamso(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void dichuyen(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void hienThi() {
        System.out.println("Toa do hien tai: (" + x + "," + y + ")");
    }
    public static void main(String[] args) {
        bai1 b1 = new bai1();
        b1.hienThi();
        b1.thamso(2,3);
        b1.hienThi();
        b1.dichuyen(7,10);
        b1.hienThi();
    }

}
