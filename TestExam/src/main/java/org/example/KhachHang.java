package org.example;

public class KhachHang {
    String maKH ;
    String hoTen ;
    int tuoi ;
    int diemTichLuy ;
    String hangThanhVien ;

    public KhachHang() {
    }

    public KhachHang(String maKH, String hoTen, int tuoi, int diemTichLuy, String hangThanhVien) {
        this.maKH = maKH;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.diemTichLuy = diemTichLuy;
        this.hangThanhVien = hangThanhVien;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getDiemTichLuy() {
        return diemTichLuy;
    }

    public void setDiemTichLuy(int diemTichLuy) {
        this.diemTichLuy = diemTichLuy;
    }

    public String getHangThanhVien() {
        return hangThanhVien;
    }

    public void setHangThanhVien(String hangThanhVien) {
        this.hangThanhVien = hangThanhVien;
    }

    @Override
    public String toString() {
        return "KhachHang{" +
                "maKH='" + maKH + '\'' +
                ", hoTen='" + hoTen + '\'' +
                ", tuoi=" + tuoi +
                ", diemTichLuy=" + diemTichLuy +
                ", hangThanhVien='" + hangThanhVien + '\'' +
                '}';
    }
}
