package com.attraction.session13_bai05.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "benh_nhan")
public class BenhNhan {

    @Id
    @Column(name = "ma_benh_nhan", nullable = false, length = 20)
    private String maBenhNhan;

    @Column(name = "ten_benh_nhan", nullable = false, length = 100)
    private String tenBenhNhan;

    public String getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(String maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public String getTenBenhNhan() {
        return tenBenhNhan;
    }

    public void setTenBenhNhan(String tenBenhNhan) {
        this.tenBenhNhan = tenBenhNhan;
    }
}

