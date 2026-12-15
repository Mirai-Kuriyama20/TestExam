package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> listSV = new ArrayList<>();
    public void addSinhVien(SinhVien sv){
        listSV.add(sv);
    }
    public List<SinhVien> getSinhVien(){
        return listSV;
    }
    public boolean suaSinhVien(SinhVien svMoi){
        if(svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("ma sinh vien khong duoc de rong");
        }
        if(svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("ten sinh vien khong duoc de rong");
        }
        if(svMoi.getTuoi()<18){
            throw new IllegalArgumentException("sinh vien phai tu 18 tuoi tro len");
        }
        if(svMoi.getDiemTrungBinh()<0f || svMoi.getDiemTrungBinh()>10f){
            throw new IllegalArgumentException("sinh vien phai tu 0 den 10 diem");
        }
        if(svMoi.getKyHoc()<0f || svMoi.getKyHoc()>6){
            throw new IllegalArgumentException("sinh vien phai dien tu ky 1 den ky 6 ");
        }
        if(svMoi.getChuyenNganh()== null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("chuyen nganh khong duoc de rong");
        }
        for(SinhVien sv : listSV){
            if(sv.getMaSV().equalsIgnoreCase(svMoi.getMaSV())){
                sv.setMaSV(svMoi.getMaSV());
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                return true;
            }
        }
    throw new IllegalArgumentException("ma sinh vien khong duoc de rong");
    }
}
