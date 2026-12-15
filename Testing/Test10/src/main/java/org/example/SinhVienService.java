package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> listSV = new ArrayList<SinhVien>();
    public void addSV(SinhVien sv){
        this.listSV.add(sv);
    }
    public List<SinhVien> getSV(){
        return listSV;
    }
    public boolean suaSinhVien(SinhVien svMoi){
        if(svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("Ma sinh vien khong duoc de rong");
        }
        if(svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("Ten sinh vien khong duoc de rong");
        }
        if(svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Chuyen nganh khong duoc de rong");
        }
        if(svMoi.getDiemTrungBinh()<0f || svMoi.getDiemTrungBinh()>10f){
            throw new IllegalArgumentException("diem trung binh phai tu 0 cho den 10");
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
