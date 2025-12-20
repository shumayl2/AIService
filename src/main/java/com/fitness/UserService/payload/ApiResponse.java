package com.fitness.UserService.payload;

import lombok.*;
import org.springframework.http.HttpStatus;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ApiResponse {

    private String message;
    private boolean status;
    private HttpStatus response;

}
