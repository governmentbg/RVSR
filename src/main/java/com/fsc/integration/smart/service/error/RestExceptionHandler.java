package com.fsc.integration.smart.service.error;

import com.fsc.integration.smart.service.dtos.DataResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@RestControllerAdvice
public class RestExceptionHandler {

    private static final String FORMAT_NOT_VALID_MESSAGE_KEY = "format.no-valid.message";
    private static final String BG_LOCALE = "bg";

    @Autowired
    private MessageSource messageSource;

    @ResponseBody
    @ExceptionHandler(HttpMessageNotReadableException.class)
    protected ResponseEntity<DataResponse> handleIllegalArgumentException(final HttpMessageNotReadableException ex) {
        List<Error> errors = new ArrayList<>();
        String message = messageSource.getMessage(
                FORMAT_NOT_VALID_MESSAGE_KEY, null, Locale.forLanguageTag(BG_LOCALE)) + " -> " + ex.getMessage();
        errors.add(new Error(message));
        return handleException(HttpStatus.BAD_REQUEST, errors);
    }

    @ResponseBody
    @ExceptionHandler(IllegalArgumentException.class)
    protected ResponseEntity<DataResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        List<Error> errors = new ArrayList<>();
        errors.add(new Error(ex.getMessage()));
        return handleException(HttpStatus.BAD_REQUEST, errors);
    }

    @ResponseBody
    @ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<DataResponse> handleMethodArgumentNotValidException(
            final MethodArgumentNotValidException ex) {
        return handleException(HttpStatus.BAD_REQUEST, buildMessage(ex));
    }

    private List<Error> buildMessage(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getFieldErrors();
        List<Error> errors = new ArrayList<>();

        for (FieldError fieldError: fieldErrors) {
            String message = fieldError.getField() + " -> " + fieldError.getDefaultMessage();
            errors.add(new Error(message));
        }

        return errors;
    }

    private ResponseEntity<DataResponse> handleException(
            final HttpStatus status,
            final List<Error> errors) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(APPLICATION_JSON);

        DataResponse errorResponse = new DataResponse(false, errors.stream()
                .map(Error::getMessage)
                .collect(Collectors.joining(",")));

        return new ResponseEntity<>(errorResponse, httpHeaders, status);
    }
}
