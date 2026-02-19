package com.example.vacation_manager.DAO.request_dao;

import com.example.vacation_manager.entity.VacationRequest;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RequestDAOImpl implements RequestDAO{

    @Autowired
    EntityManager entityManager;

    @Override
    public VacationRequest getRequest(int id) {
        return entityManager.find(VacationRequest.class, id);
    }

    @Override
    public VacationRequest addOrUpdateRequest(VacationRequest vacationRequest) {
        return entityManager.merge(vacationRequest);
    }

    @Override
    public void deleteRequest(int id) {
        entityManager.createQuery("DELETE FROM VacationRequest r WHERE r.id = :requestID")
                .setParameter("requestID", id)
                .executeUpdate();
    }

    @Override
    public List<VacationRequest> getAllRequests() {
        return entityManager.createQuery("from VacationRequest", VacationRequest.class)
                .getResultList();
    }
}
