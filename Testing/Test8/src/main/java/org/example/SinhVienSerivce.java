package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienSerivce {
    private List<SinhVien> listSV = new ArrayList<>();
    public void addSV(SinhVien sv){
        listSV.add(sv);
    }
    public List<SinhVien> showSV(){
        return listSV;
    }
    public boolean suaSV (SinhVien svMoi){
        if(svMoi.getMaSV() == null|| svMoi.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("Ma sinh vien khong duoc de rong");
        }
        if(svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("Ten sinh vien khong duoc de rong");
        }
        if(svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Chuyen nganh khong duoc de rong");
        }
        if(svMoi.getDiemTrungBinh() <0f || svMoi.getDiemTrungBinh() > 10f){
            throw new IllegalArgumentException("Diem trung binh phai tu 0 cho den 10 diem");
        }
        for(SinhVien sv : listSV){
            sv.setMaSV(svMoi.getMaSV());
            sv.setTen(svMoi.getTen());
            sv.setTuoi(svMoi.getTuoi());
            sv.setKyHoc(svMoi.getKyHoc());
            sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
            sv.setChuyenNganh(svMoi.getChuyenNganh());
        }
    return true;
    }
}
