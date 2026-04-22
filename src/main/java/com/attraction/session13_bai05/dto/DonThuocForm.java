package com.attraction.session13_bai05.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

public class DonThuocForm {

    private Long maDonThuoc;

    @NotBlank(message = "Mã bệnh nhân không được để trống")
    private String maBenhNhan;

    @NotBlank(message = "Mã thuốc không được để trống")
    private String maThuoc;

    @NotNull(message = "Ngày kê đơn không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate ngayKeDon;

    @NotNull(message = "Số lượng thuốc không được để trống")
    @Min(value = 0, message = "Số lượng thuốc không được âm")
    private Integer soLuongThuoc;

    private String ghiChu;

    public Long getMaDonThuoc() {
        return maDonThuoc;
    }

    public void setMaDonThuoc(Long maDonThuoc) {
        this.maDonThuoc = maDonThuoc;
    }

    public String getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(String maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public String getMaThuoc() {
        return maThuoc;
    }

    public void setMaThuoc(String maThuoc) {
        this.maThuoc = maThuoc;
    }

    public LocalDate getNgayKeDon() {
        return ngayKeDon;
    }

    public void setNgayKeDon(LocalDate ngayKeDon) {
        this.ngayKeDon = ngayKeDon;
    }

    public Integer getSoLuongThuoc() {
        return soLuongThuoc;
    }

    public void setSoLuongThuoc(Integer soLuongThuoc) {
        this.soLuongThuoc = soLuongThuoc;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}

