package com.attraction.session13_bai05.config;

import com.attraction.session13_bai05.entity.BenhNhan;
import com.attraction.session13_bai05.entity.Thuoc;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final SessionFactory sessionFactory;

    public DataSeeder(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void run(String... args) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            seedBenhNhan(session);
            seedThuoc(session);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null) {
                tx.rollback();
            }
            throw ex;
        }
    }

    private void seedBenhNhan(Session session) {
        if (session.createQuery("select count(b) from BenhNhan b", Long.class).getSingleResult() > 0) {
            return;
        }

        saveBenhNhan(session, "BN001", "Nguyễn Văn An");
        saveBenhNhan(session, "BN002", "Trần Thị Bình");
        saveBenhNhan(session, "BN003", "Lê Văn Cường");
    }

    private void seedThuoc(Session session) {
        if (session.createQuery("select count(t) from Thuoc t", Long.class).getSingleResult() > 0) {
            return;
        }

        saveThuoc(session, "TH001", "Paracetamol", "Viên");
        saveThuoc(session, "TH002", "Amoxicillin", "Viên");
        saveThuoc(session, "TH003", "Vitamin C", "Gói");
    }

    private void saveBenhNhan(Session session, String ma, String ten) {
        BenhNhan benhNhan = new BenhNhan();
        benhNhan.setMaBenhNhan(ma);
        benhNhan.setTenBenhNhan(ten);
        session.persist(benhNhan);
    }

    private void saveThuoc(Session session, String ma, String ten, String donViTinh) {
        Thuoc thuoc = new Thuoc();
        thuoc.setMaThuoc(ma);
        thuoc.setTenThuoc(ten);
        thuoc.setDonViTinh(donViTinh);
        session.persist(thuoc);
    }
}


