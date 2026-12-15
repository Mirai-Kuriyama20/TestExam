package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienSerivce {
    public List<SinhVien> listSV = new ArrayList<SinhVien>();
    public void addSV(SinhVien sv){
        listSV.add(sv);
    }
    public List<SinhVien> getSV(){
        return listSV;
    }
    public boolean suaSinhVien(SinhVien svMoi){
        if(svMoi.getMaSV()==null || svMoi.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("ma sinh vien khong duoc de rong");
        }
        if(svMoi.getTen()== null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("Ten sinh vien khong duoc de rong");
        }
        if(svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("chuyenNganh khong duoc de rong");
        }
        if(svMoi.getDiemTrungBinh()>0 || svMoi.getDiemTrungBinh()<10){
            throw new IllegalArgumentException("diem trung binh khong duoc de rong");
        }
        for(SinhVien sv : listSV){
            sv.setMaSV(svMoi.getMaSV());
            sv.setTen(svMoi.getTen());
            sv.setTuoi(svMoi.getTuoi());
            sv.setChuyenNganh(svMoi.getChuyenNganh());
            sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
            sv.setKyHoc(svMoi.getKyHoc());
        }
        return true;
    }
}
