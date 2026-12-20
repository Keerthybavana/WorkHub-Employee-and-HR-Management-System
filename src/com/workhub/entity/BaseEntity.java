package com.workhub.entity;

public abstract class BaseEntity {

    /** @return the primary key value of this entity */
    public abstract int getId();

    /** @return a one-line human readable description of this entity */
    public abstract String describe();

    @Override
    public String toString() {
        return describe();
    }
}