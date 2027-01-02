package dev.sorokin.eventmanager.utils;

import java.util.Objects;

public final class ValidationUtils {

    private ValidationUtils(){}

    public static void validateId(Long id){
        Objects.requireNonNull(id, "Id cannot be null");

        if (id <= 0){
            throw new IllegalArgumentException("Id must be positive");
        }
    }

}
