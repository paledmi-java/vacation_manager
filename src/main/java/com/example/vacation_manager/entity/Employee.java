package com.example.vacation_manager.entity;

import com.example.vacation_manager.enums.Role;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "department")
    private String department;

    @Column(name = "email")
    private String email;

    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<VacationRequest> vacationRequestList;

    public void addVacationRequestToEmployee(VacationRequest vacationRequest){
        if(vacationRequestList == null){
            vacationRequestList = new ArrayList<>();
        }
        vacationRequestList.add(vacationRequest);
    }

    public Employee() {
    }

    public List<VacationRequest> getVacationRequestList() {
        return vacationRequestList;
    }

    public void setVacationRequestList(List<VacationRequest> vacationRequestList) {
        this.vacationRequestList = vacationRequestList;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                '}';
    }
}
