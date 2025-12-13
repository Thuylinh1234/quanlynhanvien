package com.example.quanlynhanvien.repository;

import com.example.quanlynhanvien.dto.EmployeeSearchRequest;
import com.example.quanlynhanvien.entity.Employee;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository implements IEmployeeRepository {

    @Override
    public List<Employee> findAll() {
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            String sql = "FROM Employee e";
            Query<Employee> q = session.createQuery(sql, Employee.class);
            return q.list();
        }
    }

    @Override
    public Employee findById(String id) {
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            String sql = "SELECT * FROM employee WHERE id = :id";
            NativeQuery<Employee> query = session.createNativeQuery(sql, Employee.class);
            query.setParameter("id", id);
            Employee e = query.uniqueResult();
            if (e == null) {
                return null; // Service sẽ ném exception nếu cần
            }
            return e;
        }
    }

    @Override
    public Employee save(Employee employee) {
        Transaction transaction = null;
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.saveOrUpdate(employee);
            transaction.commit();
            return employee;
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            throw ex;
        }
    }

    @Override
    public boolean delete(String id) {
        Transaction transaction = null;
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            String hql = "DELETE FROM Employee e WHERE e.id = :id";
            Query q = session.createQuery(hql);
            q.setParameter("id", id);
            int deleted = q.executeUpdate();
            transaction.commit();
            if (deleted == 0) return false;
            return true;
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            throw ex;
        }
    }

    @Override
    public List<Employee> search(EmployeeSearchRequest request) {
        try (Session session = ConnectionUtil.sessionFactory.openSession()) {
            StringBuilder stringBuilder = new StringBuilder("FROM Employee e WHERE 1=1");
            List<Object> params = new ArrayList<>();
            if (request.getName() != null && !request.getName().isEmpty()) {
                stringBuilder.append(" AND e.name LIKE ?").append(params.size() + 1);
                params.add("%" + request.getName() + "%");
            }
            if (request.getDobFrom() != null) {
                stringBuilder.append(" AND e.dob >= ?").append(params.size() + 1);
                params.add(request.getDobFrom());
            }
            if (request.getDobTo() != null) {
                stringBuilder.append(" AND e.dob <= ?").append(params.size() + 1);
                params.add(request.getDobTo());
            }
            if (request.getGender() != null) {
                stringBuilder.append(" AND e.gender = ?").append(params.size() + 1);
                params.add(request.getGender());
            }
            if (request.getPhone() != null && !request.getPhone().isEmpty()) {
                stringBuilder.append(" AND e.phone LIKE ?").append(params.size() + 1);
                params.add("%" + request.getPhone() + "%");
            }
            if (request.getDepartmentId() != null) {
                stringBuilder.append(" AND e.department.id = ?").append(params.size() + 1);
                params.add(request.getDepartmentId());
            }
            // salary range dynamic
            if (request.getSalaryRange() != null && !request.getSalaryRange().isEmpty()) {
                switch (request.getSalaryRange()) {
                    case "lt5":
                        stringBuilder.append(" AND e.salary < 5000000"); break;
                    case "5-10":
                        stringBuilder.append(" AND e.salary BETWEEN 5000000 AND 10000000"); break;
                    case "10-20":
                        stringBuilder.append(" AND e.salary BETWEEN 10000001 AND 20000000"); break;
                    case "gt20":
                        stringBuilder.append(" AND e.salary > 20000000"); break;
                }
            }

            Query<Employee> query = session.createQuery(stringBuilder.toString(), Employee.class);
            for (int i = 0; i < params.size(); i++) {
                query.setParameter(i + 1, params.get(i));
            }
            return query.list();
        }
    }
}
