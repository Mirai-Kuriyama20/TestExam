
import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> listSV = new ArrayList<>();

    public void themSinhVien(SinhVien sv) {
        listSV.add(sv);
    }

    public List<SinhVien> getAll() {
        return listSV;
    }

    public boolean suaSinhVien(SinhVien svMoi) {
        if (svMoi == null) {
            throw new IllegalArgumentException("Đối tượng sinh viên không được null");
        }
        // Chỉ validate các trường không được để trống
        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sinh viên không được để trống");
        }
        if (svMoi.getTen() == null|| svMoi.getTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sinh viên không được để trống");
        }
        if (svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Chuyên ngành không được để trống");
        }

        // Validate điểm từ 0 - 10
        if (svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f) {
            throw new IllegalArgumentException("Điểm trung bình phải từ 0 đến 10");
        }

        for (SinhVien sv : listSV) {
            if (sv.getMaSV().equalsIgnoreCase(svMoi.getMaSV())) {
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                return true;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy mã sinh viên cần sửa");
    }
}
