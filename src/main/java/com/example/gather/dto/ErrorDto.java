package com.example.gather.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class ErrorDto {

    private long timeStamp;

    private int status;

    private String error;

    private String message;

    private String path;

}
