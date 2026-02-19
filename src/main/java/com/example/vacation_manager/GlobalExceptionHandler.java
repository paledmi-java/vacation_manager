package com.example.vacation_manager;

import com.example.vacation_manager.aspects.ValidationAspect;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationAspect.StopVacationRequestException.class)
        public String handleVacationRequestException
        (ValidationAspect.StopVacationRequestException ex, RedirectAttributes redirectAttributes){
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/createNewRequest?id=" + ex.getEmployeeId();
        }
}
