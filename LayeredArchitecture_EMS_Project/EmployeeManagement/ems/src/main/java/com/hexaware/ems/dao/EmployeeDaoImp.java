package com.hexaware.ems.dao;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hexaware.ems.entity.Employee;
import com.hexaware.ems.util.HibernateUtil;

public class EmployeeDaoImp implements IEmployeeDao {

    SessionFactory sessionFactory =
            HibernateUtil.getSessionFactory();

    @Override
    public int addEmp(Employee emp) {

        Session session = sessionFactory.openSession();

        Transaction tx = session.beginTransaction();

        session.persist(emp);

        tx.commit();

        return 1;
    }

    @Override
    public List<Employee> getAllEmployees() {

        Session session = sessionFactory.openSession();

        String hql = "from Employee";

        return session.createQuery(hql, Employee.class)
                .getResultList();
    }

    @Override
    public Employee getByEid(int eid) {

        Session session = sessionFactory.openSession();

        return session.get(Employee.class, eid);
    }

    @Override
    public int updateEmployee(Employee emp) {

        Session session = sessionFactory.openSession();

        Transaction tx = session.beginTransaction();

        session.update(emp);

        tx.commit();

        return 1;
    }

    @Override
    public int deleteByEid(int eid) {

        Session session = sessionFactory.openSession();

        Transaction tx = session.beginTransaction();

        Employee emp =
                session.get(Employee.class, eid);

        if(emp != null) {

            session.delete(emp);

            tx.commit();

            return 1;
        }

        return 0;
    }
}