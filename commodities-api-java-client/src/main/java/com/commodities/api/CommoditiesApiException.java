package com.commodities.api;

public class CommoditiesApiException extends RuntimeException {

    private final Integer statusCode;
    private final Object errorCode;
    private final Object raw;

    public CommoditiesApiException(String message) {
        this(message, null, null, null);
    }

    public CommoditiesApiException(String message, Integer statusCode, Object errorCode, Object raw) {
        super(message);
        this.statusCode = statusCode;
        this.errorCode = errorCode;
        this.raw = raw;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public Object getErrorCode() {
        return errorCode;
    }

    public Object getRaw() {
        return raw;
    }
}

