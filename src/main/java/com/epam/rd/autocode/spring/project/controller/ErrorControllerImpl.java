package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.exception.status.StatusCodes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ErrorControllerImpl implements ErrorController {

    @RequestMapping("/error")
    public ModelAndView handleError(HttpServletRequest request) {
        ModelAndView modelAndView = new ModelAndView("error-page");

        Object statusObj = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        int statusCode = statusObj != null ? Integer.parseInt(statusObj.toString()) : 500;

        StatusCodes statusEnum = switch (statusCode) {
            case 400 -> StatusCodes.BAD_REQUEST;
            case 404 -> StatusCodes.NOT_FOUND;
            case 409 -> StatusCodes.CONFLICT;
            default -> StatusCodes.SERVER_ERROR;
        };

        String statusMessage = "error." + statusEnum.name().toLowerCase().replace("_", ".");

        modelAndView.addObject("statusCode", statusCode);
        modelAndView.addObject("status", statusEnum);
        modelAndView.addObject("statusMessage", statusMessage);

        return modelAndView;
    }
}
