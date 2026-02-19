package com.example.vacation_manager.DAO.employee_dao;

import com.example.vacation_manager.entity.Employee;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

//@Repository
//public class EmployeeDAOImpl implements EmployeeDAO{
//
//    @Autowired
//    private EntityManagerFactory emf;
//
//    @Override
//    public void addEmployee(Employee employee) {
//        Session session = emf.unwrap(SessionFactory.class).openSession();
//        session.persist(employee);
//    }
//}

@Repository
public class EmployeeDAOImpl implements EmployeeDAO{

    @Autowired
    private EntityManager entityManager;

    @Override
    public Employee addOrUpdateEmployee(Employee employee) {
        return entityManager.merge(employee);
    }

    @Override
    public Employee getEmployee(int id) {
        return entityManager.find(Employee.class, id);
    }

    @Override
    public void deleteEmployee(int id) {
        entityManager.createQuery("DELETE FROM Employee e WHERE e.id = :employeeId")
                .setParameter("employeeId", id)
                .executeUpdate();
    }
}
