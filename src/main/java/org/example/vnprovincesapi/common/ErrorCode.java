package org.example.vnprovincesapi.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ErrorCode {

    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "Invalid or missing API key"),
    PROVINCE_NOT_FOUND(HttpStatus.NOT_FOUND, "Province not found"),
    WARD_NOT_FOUND(HttpStatus.NOT_FOUND, "Ward not found")

    ;

    private HttpStatus httpStatus;
    private String message;
}
