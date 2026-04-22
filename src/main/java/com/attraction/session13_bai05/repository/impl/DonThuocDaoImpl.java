package com.attraction.session13_bai05.repository.impl;

import com.attraction.session13_bai05.entity.BenhNhan;
import com.attraction.session13_bai05.entity.DonThuoc;
import com.attraction.session13_bai05.entity.Thuoc;
import com.attraction.session13_bai05.repository.DonThuocDao;
import java.util.List;
import java.util.Optional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class DonThuocDaoImpl implements DonThuocDao {

    private final SessionFactory sessionFactory;

    public DonThuocDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public List<DonThuoc> findAll() {
        String hql = "select dt from DonThuoc dt "
            + "join fetch dt.benhNhan bn "
            + "join fetch dt.thuoc t "
            + "order by dt.maDonThuoc desc";
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(hql, DonThuoc.class).getResultList();
        }
    }

    @Override
    public Optional<DonThuoc> findById(Long id) {
        String hql = "select dt from DonThuoc dt "
            + "join fetch dt.benhNhan bn "
            + "join fetch dt.thuoc t "
            + "where dt.maDonThuoc = :id";
        try (Session session = sessionFactory.openSession()) {
            return session
                .createQuery(hql, DonThuoc.class)
                .setParameter("id", id)
                .uniqueResultOptional();
        }
    }

    @Override
    public List<DonThuoc> findByMaBenhNhan(String maBenhNhan) {
        String hql = "select dt from DonThuoc dt "
            + "join fetch dt.benhNhan bn "
            + "join fetch dt.thuoc t "
            + "where lower(bn.maBenhNhan) like lower(:maBenhNhan) "
            + "order by dt.maDonThuoc desc";
        try (Session session = sessionFactory.openSession()) {
            return session
                .createQuery(hql, DonThuoc.class)
                .setParameter("maBenhNhan", "%" + maBenhNhan + "%")
                .getResultList();
        }
    }

    @Override
    public void save(DonThuoc donThuoc) {
        executeInTransaction(session -> session.persist(donThuoc));
    }

    @Override
    public void update(DonThuoc donThuoc) {
        executeInTransaction(session -> session.merge(donThuoc));
    }

    @Override
    public void deleteById(Long id) {
        executeInTransaction(session -> {
            DonThuoc entity = session.find(DonThuoc.class, id);
            if (entity != null) {
                session.remove(entity);
            }
        });
    }

    @Override
    public Optional<BenhNhan> findBenhNhanById(String maBenhNhan) {
        try (Session session = sessionFactory.openSession()) {
            return Optional.ofNullable(session.find(BenhNhan.class, maBenhNhan));
        }
    }

    @Override
    public Optional<Thuoc> findThuocById(String maThuoc) {
        try (Session session = sessionFactory.openSession()) {
            return Optional.ofNullable(session.find(Thuoc.class, maThuoc));
        }
    }

    @Override
    public List<BenhNhan> findAllBenhNhan() {
        try (Session session = sessionFactory.openSession()) {
            return session
                .createQuery("from BenhNhan order by maBenhNhan", BenhNhan.class)
                .getResultList();
        }
    }

    @Override
    public List<Thuoc> findAllThuoc() {
        try (Session session = sessionFactory.openSession()) {
            return session
                .createQuery("from Thuoc order by maThuoc", Thuoc.class)
                .getResultList();
        }
    }

    private void executeInTransaction(SessionWork sessionWork) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            sessionWork.accept(session);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null) {
                tx.rollback();
            }
            throw ex;
        }
    }

    @FunctionalInterface
    private interface SessionWork {
        void accept(Session session);
    }
}



