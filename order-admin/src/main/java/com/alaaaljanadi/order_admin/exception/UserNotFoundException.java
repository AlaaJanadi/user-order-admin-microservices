package com.alaaaljanadi.order_admin.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long userId) {
        super(String.format("User with ID %d does not exist. Cannot create order.", userId));
    }

    public UserNotFoundException(String message) {
        super(message);
    }
}
