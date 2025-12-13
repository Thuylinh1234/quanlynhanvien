package com.example.quanlynhanvien.repository;


import com.example.quanlynhanvien.entity.Department;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DepartmentRepository implements IDepartmentRepository {

    @Override
    public List<Department> findAll() {
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            String hql = "FROM Department";
            Query<Department> query = session.createQuery(hql, Department.class);
            return query.list();
        }
    }

    @Override
    public Department findById(Integer id) {
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            String sql = "SELECT * FROM department WHERE id = :id";
            Query<Department> query = session.createNativeQuery(sql, Department.class);
            query.setParameter("id", id);
            return query.uniqueResult();
        }
    }

    @Override
    public Department save(Department department) {
        Transaction transaction = null;
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.saveOrUpdate(department);
            transaction.commit();
            return department;
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            throw ex;
        }
    }

    @Override
    public boolean delete(Integer id) {
        Transaction transaction = null;
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            String hql = "DELETE FROM Department d WHERE d.id = :id";
            Query q = session.createQuery(hql);
            q.setParameter("id", id);
            int deleted = q.executeUpdate();
            transaction.commit();
            return deleted > 0;
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            throw ex;
        }
    }
}
