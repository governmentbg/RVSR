package com.fsc.integration.smart.service.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

import java.util.Collection;
import java.util.Locale;

public class CustomNotEmptyValidatorForCollection implements ConstraintValidator<CustomNotEmpty, Collection> {

    private static final String COLLECTION_NOT_EMPTY_MESSAGE_KEY = "collection.not-empty.message";
    private static final String BG_LOCALE = "bg";

    @Autowired
    private MessageSource messageSource;

    @Override
    public boolean isValid(Collection collection, ConstraintValidatorContext constraintValidatorContext) {

        if (collection == null) {
            constraintValidatorContext.getDefaultConstraintMessageTemplate();
            return false;
        }
        constraintValidatorContext.disableDefaultConstraintViolation();
        constraintValidatorContext.buildConstraintViolationWithTemplate(
                messageSource.getMessage(COLLECTION_NOT_EMPTY_MESSAGE_KEY, null, Locale.forLanguageTag(BG_LOCALE)))
                .addConstraintViolation();
        return collection.size() > 0;
    }
}
