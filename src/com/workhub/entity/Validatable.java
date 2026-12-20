package com.workhub.entity;

import com.workhub.exception.ValidationException;

public interface Validatable {

    /**
     * Checks all business rules of the object.
     *
     * @throws ValidationException if any rule is violated
     */
    void validate() throws ValidationException;
}