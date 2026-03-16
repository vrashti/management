package com.emp.management.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseEnvelope<T> {

    private T data;

    private String message;

    private int status;
}