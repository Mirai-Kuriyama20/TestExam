package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    public List<SinhVien> listSV = new ArrayList<SinhVien>();
    public void addSinhVien(SinhVien sv){
        listSV.add(sv);
    }
    public List<SinhVien> getSinhVien(){
        return listSV;
    }
    public boolean suaSinhVien(SinhVien svMoi){
        if(svMoi.getMaSV()== null || svMoi.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("ma sinh vien khong duoc de rong");
        }
        if(svMoi.getTen()== null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("ten sinh vien khong duoc de rong");
        }
        if(svMoi.getChuyenNganh()== null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Chuyen nganh khong duoc de rong");
        }
        if(svMoi.getDiemTrungBinh()<0f||svMoi.getDiemTrungBinh()>10f){
            throw new IllegalArgumentException("Diem trung binh phai tu 0 den 10 diem");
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
