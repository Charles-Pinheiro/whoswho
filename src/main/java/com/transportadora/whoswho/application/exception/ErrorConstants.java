package com.transportadora.whoswho.application.exception;

import lombok.Getter;

@Getter
public enum ErrorConstants {

    COUNTRY_CODE_ALREADY_EXISTS("This Country Code is already used"),
    REGION_ALREADY_EXISTS("This Region already exists for this Country"),
    ;

    private final String message;

    ErrorConstants(String message) {
        this.message = message;
    }
}
