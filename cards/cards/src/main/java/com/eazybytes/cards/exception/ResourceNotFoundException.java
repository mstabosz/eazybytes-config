package com.eazybytes.cards.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String resourceName, String fieldName, String value){
        String errorMessage = resourceName +" not found on search of " +fieldName +" with value " +value;
        super(errorMessage);
    }
}
