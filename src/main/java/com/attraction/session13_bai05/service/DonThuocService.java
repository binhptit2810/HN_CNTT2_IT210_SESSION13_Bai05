package com.attraction.session13_bai05.service;

import com.attraction.session13_bai05.dto.DonThuocForm;
import com.attraction.session13_bai05.entity.BenhNhan;
import com.attraction.session13_bai05.entity.DonThuoc;
import com.attraction.session13_bai05.entity.Thuoc;
import java.util.List;

public interface DonThuocService {

    List<DonThuoc> findAll();

    DonThuocForm findFormById(Long id);

    List<DonThuoc> searchByMaBenhNhan(String maBenhNhan);

    void create(DonThuocForm form);

    void update(Long id, DonThuocForm form);

    void delete(Long id);

    List<BenhNhan> findAllBenhNhan();

    List<Thuoc> findAllThuoc();
}

