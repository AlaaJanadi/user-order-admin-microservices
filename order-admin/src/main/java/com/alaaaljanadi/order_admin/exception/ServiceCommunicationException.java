package com.alaaaljanadi.order_admin.exception;

public class ServiceCommunicationException extends RuntimeException {
    public ServiceCommunicationException(String service, String message) {
        super(String.format("Failed to communicate with %s service: %s", service, message));
    }

    public ServiceCommunicationException(String service, Throwable cause) {
        super(String.format("Failed to communicate with %s service", service), cause);
    }
}
