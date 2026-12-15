package org.example;

import java.util.ArrayList;
import java.util.List;

public class KhachHangService {
    private List<KhachHang> listKH = new ArrayList<>();
    public boolean addKhachHang(KhachHang addKH){
        if(addKH.getMaKH()==null || addKH.getMaKH().trim().isEmpty()){
            throw new IllegalArgumentException("ma khach hang khong duoc null");
        }
        if(addKH.getHoTen()==null || addKH.getHoTen().trim().isEmpty()){
            throw new IllegalArgumentException("ho khach hang khong duoc null");
        }
        if(addKH.getTuoi()<0){
            throw new NullPointerException("tuoi khach hang khong duoc duoi 0");
        }
        if(addKH.getDiemTichLuy()<0 || addKH.getDiemTichLuy()>10000){
            throw new NullPointerException("diem tich luy duoc tu 0 den 10000");
        }
        if(addKH.getHangThanhVien()==null || addKH.getHangThanhVien().trim().isEmpty()){
            throw new IllegalArgumentException("hang thanh vien khong duoc null");
        }
        for(KhachHang khachHang : listKH){
            khachHang.setMaKH(addKH.getMaKH());
            khachHang.setHoTen(addKH.getHoTen());
            khachHang.setTuoi(addKH.getTuoi());
            khachHang.setDiemTichLuy(addKH.getDiemTichLuy());
            khachHang.setHangThanhVien(addKH.getHangThanhVien());
        }
        return true;
    }
    public List<KhachHang> getListKhachHang(){
        return listKH;
    }
}
