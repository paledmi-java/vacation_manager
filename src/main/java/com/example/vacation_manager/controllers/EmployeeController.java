package com.example.vacation_manager.controllers;

import com.example.vacation_manager.entity.Employee;
import com.example.vacation_manager.entity.VacationRequest;
import com.example.vacation_manager.enums.Role;
import com.example.vacation_manager.enums.Status;
import com.example.vacation_manager.service.employee_service.EmployeeService;
import com.example.vacation_manager.service.requests_service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// все методы CRUD для сотрудников
@Controller
public class EmployeeController {

    @Autowired
    RequestService requestService;

    @Autowired
    EmployeeService employeeService;
//    @GetMapping("/loginOrSighUp")
//    public String loginOrSighUp

    @GetMapping("/askInfo")
    public String askRole(Model model){
        Employee employee = new Employee();
        model.addAttribute("employee", employee);
        model.addAttribute("roles", Role.values());
        return "employee-enter";
    }

    @PostMapping("/showUserInterface")
    public String showUserInterface(@ModelAttribute("employee") Employee employee, Model model){

        Employee savedEmployee = employeeService.addOrUpdateEmployee(employee);
        Role role = savedEmployee.getRole();
        model.addAttribute("id", savedEmployee.getId());

        if(role.equals(Role.USER)){
            model.addAttribute("employee", savedEmployee);
            return "user-screen";
        } else {
            return "redirect:/showAdminInterface?id=" + savedEmployee.getId();
        }
    }

    @GetMapping("/showAdminInterface")
    public String showAdminInterface(@RequestParam("id") int id, Model model){
//        Employee employee = employeeService.getEmployee(id);
        List<VacationRequest> requestsList = requestService.getAllRequests();
        model.addAttribute("requestsList", requestsList);
        model.addAttribute("id", id);
        return "admin-screen";
    }

    @GetMapping("/showAllUsersRequests")
    public String showAllUsersRequests(@RequestParam("id") int id, Model model){
        Employee employee = employeeService.getEmployee(id);
        if(employee==null){
            model.addAttribute("errorMessage", "Employee with id=" + id + " not found!");
            return "error-page";
        }
        List<VacationRequest> requestsList = employee.getVacationRequestList();
        if(requestsList==null){
            requestsList = new ArrayList<>();
        }
        model.addAttribute("employee", employee);
        model.addAttribute("requestsList", requestsList);
        return "user-requests";
    }

    @GetMapping("/createNewRequest")
    public String createNewRequest(@RequestParam("id") int id, Model model){
        Employee employee = employeeService.getEmployee(id);
//        model.addAttribute("employee", employee);
        VacationRequest request = new VacationRequest();
//        Employee employee = new Employee();
        request.setEmployee(employee);
        model.addAttribute("id", id);
        model.addAttribute("request", request);
        return "new-request-form";
    }

//    @PostMapping("/saveRequest")
//    public String saveRequest(@ModelAttribute("request") VacationRequest vacationRequest, Model model){
//
//        Employee employee = employeeService.getEmployee(vacationRequest.getEmployee().getId());
//        vacationRequest.setEmployee(employee);
//        employee.addVacationRequestToEmployee(vacationRequest);
//
//        employeeService.addOrUpdateEmployee(employee);
//        model.addAttribute("employee", employee);
//        List<VacationRequest> requestsList = employee.getVacationRequestList();
//        model.addAttribute("requestsList", requestsList);
//
//        return "redirect:/showAllUsersRequests?id=" + employee.getId();
//    }

    @PostMapping("/saveRequest")
    public String saveRequest(@ModelAttribute("request") VacationRequest vacationRequest, Model model) {

        Employee employee = employeeService.getEmployee(vacationRequest.getEmployee().getId());
        vacationRequest.setEmployee(employee);
        vacationRequest = requestService.addOrUpdateRequest(vacationRequest);
        employee.addVacationRequestToEmployee(vacationRequest);
        employeeService.addOrUpdateEmployee(employee);
        model.addAttribute("employee", employee);
        model.addAttribute("requestsList", employee.getVacationRequestList());

        return "redirect:/userMenu?id=" + employee.getId();
    }

    @GetMapping("/userMenu")
    public String userMenu(@RequestParam("id") int id, Model model) {
        Employee employee = employeeService.getEmployee(id);
        model.addAttribute("employee", employee);
        return "user-screen"; // твоя главная страница для пользователя
    }


    @GetMapping("/showRequest")
    public String showRequest(@RequestParam("requestId") int requestId, @RequestParam("id") int userId, Model model){
        VacationRequest request = requestService.getRequest(requestId);
        model.addAttribute("id", userId);
        model.addAttribute("request", request);
        return "single-request";
    }

    @GetMapping("/goBack")
    public String goBack(@RequestParam("requestId") int requestId, @RequestParam("id") int id, Model model){
//        VacationRequest vacationRequest = requestService.getRequest(requestId);
        Employee employee = employeeService.getEmployee(id);
        if(employee.getRole().equals(Role.USER)){
//            model.addAttribute("employee", employee);
//            List<VacationRequest> requestsList = employee.getVacationRequestList();
//            model.addAttribute("requestsList", requestsList);
            return "redirect:/showAllUsersRequests?id=" + id;
        } else if(employee.getRole().equals(Role.ADMIN)){
            return "redirect:/showAdminInterface?id=" + id;
        } else return "error-page";
    }

    @PostMapping("/deleteRequest")
    public String deleteRequest(@RequestParam("requestId") int id, Model model){
        VacationRequest vacationRequest = requestService.getRequest(id);
        Employee employee = vacationRequest.getEmployee();
        requestService.deleteRequest(id);
        return "redirect:/showAllUsersRequests?id=" + employee.getId();
    }

    @PostMapping("/approveRequest")
    public String approveRequest(@RequestParam ("requestId") int requestId, @RequestParam("id") int id){
        VacationRequest vacationRequest = requestService.getRequest(requestId);
        vacationRequest.setStatus(Status.APPROVED);
        requestService.addOrUpdateRequest(vacationRequest);
        return "redirect:/showAdminInterface?id=" + id;
    }

    @GetMapping("/addRejectComment")
    public String addComment(@RequestParam("requestId") int requestId,
                             @RequestParam("id") int id, Model model){
        VacationRequest vacationRequest = requestService.getRequest(requestId);
        model.addAttribute("request",vacationRequest);
        model.addAttribute("id", id);
        return "add-reject-comment";
    }


    @PostMapping("/rejectRequest")
    public String rejectRequest(@ModelAttribute ("request") VacationRequest vacationRequest
            , @RequestParam("adminId") int adminId){
        int reqId = vacationRequest.getId();
        VacationRequest vacationRequestBD = requestService.getRequest(reqId);
        vacationRequestBD.setComment(vacationRequest.getComment());
        vacationRequestBD.setStatus(Status.REJECTED);
        requestService.addOrUpdateRequest(vacationRequestBD);
        return "redirect:/showAdminInterface?id=" + adminId;
    }
}
