package com.fsc.integration.smart.service.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target(ElementType.FIELD)
@Retention(RUNTIME)
@Constraint(validatedBy = CustomNotEmptyValidatorForCollection.class)
@Repeatable(CustomNotEmpty.List.class)
public @interface CustomNotEmpty {

    String message() default "{not-null.message}";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };


    @Target({ FIELD })
    @Retention(RUNTIME)
    @Documented
    public @interface List {
        CustomNotEmpty[] value();
    }
}
