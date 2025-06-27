package com.oxiane.oxcafe.model.validation.impl;

import com.oxiane.oxcafe.model.validation.EnumSubset;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class EnumSubsetValidator implements ConstraintValidator<EnumSubset, Enum<?>> {

    private Set<String> allowedValues;

    @Override
    public void initialize(EnumSubset annotation) {
        allowedValues = new HashSet<>(Arrays.asList(annotation.anyOf()));
    }

    @Override
    public boolean isValid(Enum<?> value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // accepte null, sauf si @NotNull est ajouté
        }
        return allowedValues.contains(value.name());
    }
}