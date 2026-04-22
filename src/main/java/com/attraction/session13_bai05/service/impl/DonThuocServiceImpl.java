package com.attraction.session13_bai05.service.impl;

import com.attraction.session13_bai05.dto.DonThuocForm;
import com.attraction.session13_bai05.entity.BenhNhan;
import com.attraction.session13_bai05.entity.DonThuoc;
import com.attraction.session13_bai05.entity.Thuoc;
import com.attraction.session13_bai05.repository.DonThuocDao;
import com.attraction.session13_bai05.service.DonThuocService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DonThuocServiceImpl implements DonThuocService {

    private final DonThuocDao donThuocDao;

    public DonThuocServiceImpl(DonThuocDao donThuocDao) {
        this.donThuocDao = donThuocDao;
    }

    @Override
    public List<DonThuoc> findAll() {
        return donThuocDao.findAll();
    }

    @Override
    public DonThuocForm findFormById(Long id) {
        DonThuoc donThuoc = donThuocDao.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn thuốc có mã: " + id));

        DonThuocForm form = new DonThuocForm();
        form.setMaDonThuoc(donThuoc.getMaDonThuoc());
        form.setMaBenhNhan(donThuoc.getBenhNhan().getMaBenhNhan());
        form.setMaThuoc(donThuoc.getThuoc().getMaThuoc());
        form.setNgayKeDon(donThuoc.getNgayKeDon());
        form.setSoLuongThuoc(donThuoc.getSoLuongThuoc());
        form.setGhiChu(donThuoc.getGhiChu());
        return form;
    }

    @Override
    public List<DonThuoc> searchByMaBenhNhan(String maBenhNhan) {
        if (maBenhNhan == null || maBenhNhan.isBlank()) {
            return donThuocDao.findAll();
        }
        return donThuocDao.findByMaBenhNhan(maBenhNhan.trim());
    }

    @Override
    public void create(DonThuocForm form) {
        DonThuoc donThuoc = mapFormToEntity(form, new DonThuoc());
        donThuocDao.save(donThuoc);
    }

    @Override
    public void update(Long id, DonThuocForm form) {
        DonThuoc entity = donThuocDao.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn thuốc có mã: " + id));
        mapFormToEntity(form, entity);
        donThuocDao.update(entity);
    }

    @Override
    public void delete(Long id) {
        donThuocDao.deleteById(id);
    }

    @Override
    public List<BenhNhan> findAllBenhNhan() {
        return donThuocDao.findAllBenhNhan();
    }

    @Override
    public List<Thuoc> findAllThuoc() {
        return donThuocDao.findAllThuoc();
    }

    private DonThuoc mapFormToEntity(DonThuocForm form, DonThuoc target) {
        BenhNhan benhNhan = donThuocDao.findBenhNhanById(form.getMaBenhNhan())
            .orElseThrow(() -> new IllegalArgumentException("Mã bệnh nhân không tồn tại: " + form.getMaBenhNhan()));
        Thuoc thuoc = donThuocDao.findThuocById(form.getMaThuoc())
            .orElseThrow(() -> new IllegalArgumentException("Mã thuốc không tồn tại: " + form.getMaThuoc()));

        target.setBenhNhan(benhNhan);
        target.setThuoc(thuoc);
        target.setNgayKeDon(form.getNgayKeDon());
        target.setSoLuongThuoc(form.getSoLuongThuoc());
        target.setGhiChu(form.getGhiChu());

        /*
         * Phân tích lỗi LazyInitializationException:
         * - Nếu danh sách đơn thuốc chứa quan hệ LAZY (benhNhan, thuoc) mà View truy cập
         *   sau khi Session đã đóng, Hibernate sẽ ném LazyInitializationException.
         * - Cách khắc phục trong bài này:
         *   1) Toàn bộ logic đọc dữ liệu nằm trong service @Transactional.
         *   2) DAO dùng JOIN FETCH để nạp sẵn dữ liệu cần hiển thị trước khi trả về View.
         *   3) Không truy cập thực thể LAZY ở ngoài biên transaction.
         */
        return target;
    }
}


