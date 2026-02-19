package com.example.vacation_manager.aspects;

import com.example.vacation_manager.entity.VacationRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@Aspect
public class ValidationAspect {
//
//    @Around("execution(* com.example.vacation_manager.service.requests_service..*.addOrUpdateRequest(..))")
//    public Object test(ProceedingJoinPoint pjp) throws Throwable {
//        System.out.println("ASPECT WORKS");
//        return pjp.proceed();
//    }

    @Around("execution(* com.example.vacation_manager.service.requests_service.RequestService.addOrUpdateRequest(..))")
    public Object serviceAddMethodsResultValidationAroundAdvice
            (ProceedingJoinPoint proceedingJoinPoint) throws Throwable{

        System.out.println("THIS IS AROUND ADVICE");

        Object[] args = proceedingJoinPoint.getArgs();
        VacationRequest vacationRequest = (VacationRequest) args[0];

        if(vacationRequest.getEndDate().isBefore(vacationRequest.getStartDate())){
            throw new StopVacationRequestException("End date can't be before start date",
                    vacationRequest.getEmployee().getId());
        }

        long daysBetween = ChronoUnit.DAYS.between
                (vacationRequest.getStartDate(), vacationRequest.getEndDate());

        if(daysBetween>30){
            throw new StopVacationRequestException("Vacation can't me more than 30 days",
                    vacationRequest.getEmployee().getId());
        }

        LocalDate newStart = vacationRequest.getStartDate();
        LocalDate newEnd = vacationRequest.getEndDate();

        List<VacationRequest> vacationRequestList = vacationRequest.getEmployee().getVacationRequestList();
        for(VacationRequest request : vacationRequestList){

            if (request.getId() != 0 && request.getId() == vacationRequest.getId()) {
                continue;
            }

            LocalDate existingStart = request.getStartDate();
            LocalDate existingEnd = request.getEndDate();
            if(!newStart.isAfter(existingEnd) && !existingStart.isAfter(newEnd)){
                throw new StopVacationRequestException("New and existing vacation date can't overlap",
                        vacationRequest.getEmployee().getId());
            }

        }

        return proceedingJoinPoint.proceed();
    }

    public static class StopVacationRequestException extends RuntimeException{
        private final int employeeId;

        public StopVacationRequestException(String message, int employeeId){
            super(message);
            this.employeeId = employeeId;
        }

        public int getEmployeeId() {
            return employeeId;
        }
    }

}
