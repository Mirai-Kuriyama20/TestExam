package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> listSV = new ArrayList<>();
    public void addSV(SinhVien sv){
        listSV.add(sv);
    }
    public List<SinhVien> showSV(){
        return listSV;
    }
    public boolean suaSV(SinhVien svMoi){
        if(svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("ma sinh vien khong duoc de rong");
        }
        if(svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("ten sing vien khong duoc de rong");
        }
        if(svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("chuyen nganh khong duoc de rong");
        }
        if(svMoi.getDiemTrungBinh()<0f || svMoi.getDiemTrungBinh()>10f){
            throw new IllegalArgumentException("diem trung binh phai tu 0 den 10");
        }
        for(SinhVien sv : listSV){
            sv.setMaSV(svMoi.getMaSV());
            sv.setTen(svMoi.getTen());
            sv.setTuoi(svMoi.getTuoi());
            sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
            sv.setKyHoc(svMoi.getKyHoc());
            sv.setChuyenNganh(svMoi.getChuyenNganh());
        }
        return true;
    }
}
