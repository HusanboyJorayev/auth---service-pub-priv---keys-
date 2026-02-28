package org.example.authservice.model.res;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GlobalResponse implements Serializable {

    private String message;
    private Integer code;
    private Object data;
    private List<Object> list;

    public static GlobalResponse success(HttpStatus status) {
        return GlobalResponse.builder()
                .message(status.name())
                .code(status.value())
                .build();
    }

    public static GlobalResponse success(HttpStatus status, Object data) {
        return GlobalResponse.builder()
                .message(status.name())
                .code(status.value())
                .data(data)
                .build();
    }

    public static GlobalResponse error(HttpStatus status, Object data) {
        return GlobalResponse.builder()
                .message(status.name())
                .code(status.value())
                .data(data)
                .build();
    }

    public static GlobalResponse success(HttpStatus status, List<Object> data) {
        return GlobalResponse.builder()
                .message(status.name())
                .code(status.value())
                .list(data)
                .build();
    }

    public static GlobalResponse error(HttpStatus status) {
        return GlobalResponse.builder()
                .message(status.name())
                .code(status.value())
                .build();
    }
    public static GlobalResponse error(String message) {
        return GlobalResponse.builder()
                .message(message)
                .code(HttpStatus.BAD_REQUEST.value())
                .build();
    }

    public static GlobalResponse exception(Exception e, HttpStatus status) {
        return GlobalResponse.builder()
                .message(e.getMessage())
                .code(status.value())
                .build();
    }
}
