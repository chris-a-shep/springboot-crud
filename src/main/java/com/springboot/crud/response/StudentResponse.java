package com.springboot.crud.response;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class StudentResponse {
    private int status;
    private String message;

    public StudentResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }
}
