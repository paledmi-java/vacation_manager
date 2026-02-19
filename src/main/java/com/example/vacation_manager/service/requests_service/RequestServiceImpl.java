package com.example.vacation_manager.service.requests_service;

import com.example.vacation_manager.DAO.request_dao.RequestDAO;
import com.example.vacation_manager.entity.VacationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RequestServiceImpl implements RequestService{

    @Autowired
    RequestDAO requestDAO;

    @Override
    @Transactional
    public VacationRequest getRequest(int id) {
       return requestDAO.getRequest(id);
    }

    @Override
    @Transactional
    public VacationRequest addOrUpdateRequest(VacationRequest vacationRequest) {
       return requestDAO.addOrUpdateRequest(vacationRequest);
    }

    @Override
    @Transactional
    public void deleteRequest(int id) {
        requestDAO.deleteRequest(id);
    }

    @Override
    @Transactional
    public List<VacationRequest> getAllRequests() {
        return requestDAO.getAllRequests();
    }
}
