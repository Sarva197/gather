package com.example.gather.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private String message;
    private int statusCode;

    private T data;

    private Integer index;
    private Integer totalPages;
    private Long totalElements;

    private String error;
}
