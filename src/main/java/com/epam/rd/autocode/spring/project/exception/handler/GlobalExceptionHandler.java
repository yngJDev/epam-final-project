package com.epam.rd.autocode.spring.project.exception.handler;


import com.epam.rd.autocode.spring.project.exception.AlreadyExistException;
import com.epam.rd.autocode.spring.project.exception.InvalidDataException;
import com.epam.rd.autocode.spring.project.exception.status.StatusCodes;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    public StatusCodes statusCodes;

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(NoResourceFoundException.class)
    public String handleNotFoundException(HttpServletRequest request, Model model, NoResourceFoundException exception) {
        return handleException(request, model, exception, StatusCodes.NOT_FOUND);
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(AlreadyExistException.class)
    public String handleAlreadyExistsException(HttpServletRequest request, Model model, AlreadyExistException exception) {
        return handleException(request, model, exception, StatusCodes.CONFLICT);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InvalidDataException.class)
    public String handleInvalidDataException(HttpServletRequest request, Model model, InvalidDataException exception) {
        return handleException(request, model, exception, StatusCodes.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(HttpServletRequest request, Model model, Exception exception) {
        return handleException(request, model, exception, StatusCodes.SERVER_ERROR);
    }

    private String handleException(HttpServletRequest request, Model model, Exception exception, StatusCodes status) {
        String statusMessage = "error." + status.name().toLowerCase().replace("_", ".");

        model.addAttribute("statusCode", status.getHttpCode());
        model.addAttribute("status", status);
        model.addAttribute("statusMessage", statusMessage);

        return "error-page";
    }
}
