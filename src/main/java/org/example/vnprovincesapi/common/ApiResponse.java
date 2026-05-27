package org.example.vnprovincesapi.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse <T> {

    @Schema(example = "true")
    private boolean success;

    @Schema(example = "PROVINCE_NOT_FOUND")
    private String codeName;

    @Schema(example = "OK")
    private HttpStatus httpStatus;

    @Schema(example = "Request successful")
    private String message;

    @Schema(description = "Payload data")
    private T data;

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .httpStatus(HttpStatus.OK)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(ErrorCode code) {
        return ApiResponse.<T>builder()
                .success(false)
                .codeName(code.name())
                .httpStatus(code.getHttpStatus())
                .message(code.getMessage())
                .build();
    }

}
