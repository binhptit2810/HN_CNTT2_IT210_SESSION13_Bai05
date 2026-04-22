package com.attraction.session13_bai05.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "thuoc")
public class Thuoc {

    @Id
    @Column(name = "ma_thuoc", nullable = false, length = 20)
    private String maThuoc;

    @Column(name = "ten_thuoc", nullable = false, length = 100)
    private String tenThuoc;

    @Column(name = "don_vi_tinh", nullable = false, length = 30)
    private String donViTinh;

    public String getMaThuoc() {
        return maThuoc;
    }

    public void setMaThuoc(String maThuoc) {
        this.maThuoc = maThuoc;
    }

    public String getTenThuoc() {
        return tenThuoc;
    }

    public void setTenThuoc(String tenThuoc) {
        this.tenThuoc = tenThuoc;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }
}

