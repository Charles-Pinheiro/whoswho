package com.transportadora.whoswho.application.exception;

import lombok.Getter;

@Getter
public enum ErrorConstants {

    COUNTRY_CODE_ALREADY_EXISTS("This Country Code is already used"),
    REGION_ALREADY_EXISTS("This Region already exists for this Country"),
    STATE_NAME_ALREADY_EXISTS("This State name is already used in this Region"),
    STATE_ACRONYM_ALREADY_EXISTS("This State acronym is already used in this Region"),
    BRANCH_NAME_ALREADY_EXISTS("This Branch name is already used"),
    BRANCH_ADDRESS_ALREADY_EXISTS("This Branch address is already used"),
    BRANCH_STATE_DOES_NOT_BELONG_TO_COUNTRY("This State does not belong to the Branch Country"),
    EMPLOYEE_EMAIL_ALREADY_EXISTS("This Employee email is already used"),
    EMPLOYEE_PHONE_ALREADY_EXISTS("This Employee phone is already used"),
    USER_EMAIL_ALREADY_EXISTS("This User email is already used"),
    USER_ROLE_REQUIRES_BRANCH("ADMIN and USER roles require a Branch"),
    USER_NOT_FOUND("User not found"),
    AUTHENTICATED_USER_NOT_FOUND("Authenticated user not found"),
    USER_ACCESS_DENIED("You do not have permission to manage this User"),
    ADMIN_MUST_HAVE_BRANCH("The authenticated ADMIN must have a Branch"),
    ADMIN_CAN_ONLY_MANAGE_USERS("ADMIN can only manage USER role accounts from the same Branch"),
    INVALID_OR_EXPIRED_JWT_TOKEN("Invalid or expired authentication token"),
    INVALID_AUTHENTICATION_JWT_TOKEN("Invalid authentication token"),
    INVALID_CREDENTIALS("Invalid email or password"),
    ;

    private final String message;

    ErrorConstants(String message) {
        this.message = message;
    }
}
