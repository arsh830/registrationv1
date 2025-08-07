package com.api1.payload;

import java.util.Date;

public class ErrorDto {

    private String message;
    private Date date;
    private String uri;

    public ErrorDto(String message, Date date, String uri) {
        this.message = message;
        this.date = date;
        this.uri = uri;
    }



}
