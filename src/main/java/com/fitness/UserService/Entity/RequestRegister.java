package com.fitness.UserService.Entity;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class RequestRegister {

    @Email(message = "Invalid email syntax")
    @NotBlank(message = "Please enter an email ")
    private String email;

    @NotBlank(message = "Please enter the Password")
    @Size(min = 6,message = "Password must be of atleast 6 charachters")
    private String password;
    private String firstname;
    private String lastname;
}
