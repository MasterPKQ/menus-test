package com.app.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;
    private Integer pageNumber;
    private Integer pageLimit;

    public static <T> ApiResponse<T> of(ResponseStatus status, String message, T data) {
        return ApiResponse.<T>builder()
                .code(status.getCode())
                .message(message != null ? message : status.getLabel())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> list(ResponseStatus status, String message, T data, Integer pageNumber, Integer pageLimit) {
        return ApiResponse.<T>builder()
                .code(status.getCode())
                .message(message != null ? message : status.getLabel())
                .data(data)
                .pageNumber(pageNumber)
                .pageLimit(pageLimit)
                .build();
    }
}
