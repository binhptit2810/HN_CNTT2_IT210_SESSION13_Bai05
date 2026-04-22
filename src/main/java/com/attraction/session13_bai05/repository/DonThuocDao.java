package com.attraction.session13_bai05.repository;

import com.attraction.session13_bai05.entity.BenhNhan;
import com.attraction.session13_bai05.entity.DonThuoc;
import com.attraction.session13_bai05.entity.Thuoc;
import java.util.List;
import java.util.Optional;

public interface DonThuocDao {

    List<DonThuoc> findAll();

    Optional<DonThuoc> findById(Long id);

    List<DonThuoc> findByMaBenhNhan(String maBenhNhan);

    void save(DonThuoc donThuoc);

    void update(DonThuoc donThuoc);

    void deleteById(Long id);

    Optional<BenhNhan> findBenhNhanById(String maBenhNhan);

    Optional<Thuoc> findThuocById(String maThuoc);

    List<BenhNhan> findAllBenhNhan();

    List<Thuoc> findAllThuoc();
}

