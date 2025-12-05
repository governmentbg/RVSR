package com.fsc.integration.smart.service.validator;

import com.fsc.integration.smart.service.dtos.EsmaShortContext;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.Month;

public class ReportingPeriodValidator implements ConstraintValidator<ReportingPeriod, EsmaShortContext> {

    @Override
    public boolean isValid(EsmaShortContext esmaShortContext, ConstraintValidatorContext constraintValidatorContext) {
        return validateReportingPeriod(
                esmaShortContext.getFromDate().toLocalDate(), esmaShortContext.getToDate().toLocalDate());
    }

    @Override
    public void initialize(ReportingPeriod constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    private boolean validateReportingPeriod(LocalDate reportingStartDate, LocalDate reportingEndDate) {
        if (reportingStartDate.getDayOfMonth() == 1) {
            switch (reportingStartDate.getMonth()) {
                case JANUARY:
                    return reportingEndDate.getMonth().equals(Month.MARCH)
                            && reportingEndDate.getDayOfMonth() == 31;
                case APRIL:
                    return reportingEndDate.getMonth().equals(Month.JUNE)
                            && reportingEndDate.getDayOfMonth() == 30;
                case JULY:
                    return reportingEndDate.getMonth().equals(Month.SEPTEMBER)
                            && reportingEndDate.getDayOfMonth() == 30;
                case OCTOBER:
                    return reportingEndDate.getMonth().equals(Month.DECEMBER)
                            && reportingEndDate.getDayOfMonth() == 31;
                default:
                    return false;
            }
        } else {
            return false;
        }
    }
}