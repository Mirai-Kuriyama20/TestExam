package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> listSV = new ArrayList<SinhVien>();
    public void themSinhVien(SinhVien sv){
        listSV.add(sv);
    }
    public List<SinhVien> getListSV(){
        return listSV;
    }
    public boolean suaSinhVien(SinhVien svMoi){
        if(svMoi.getMaSV()==null){
        throw new IllegalArgumentException("Ma sinh vien khong duoc de rong");
        }
        if(svMoi.getChuyenNganh()==null || svMoi.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Chuyen nganh khong duoc de rong");
        }
        if(svMoi.getTen()==null || svMoi.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("Ten duoc khong duoc de rong");
        }
        if(svMoi.getDiemTrungBinh()<0f || svMoi.getDiemTrungBinh()>10f){
            throw new IllegalArgumentException("Diem hoc phai tu 0 den 10");
        }
        for(SinhVien sv : listSV ){
            sv.setMaSV(svMoi.getMaSV());
            sv.setChuyenNganh(svMoi.getChuyenNganh());
            sv.setTen(svMoi.getTen());
            sv.setTuoi(svMoi.getTuoi());
            sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
            sv.setKyHoc(svMoi.getKyHoc());
        }
        return true;
    }

}
