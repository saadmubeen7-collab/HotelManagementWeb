package com.hotelmanagement.exception;

public class RoomUnavailableException
        extends BusinessException {

    public RoomUnavailableException(String message) {
        super(message);
    }
}