package com.ducat.helloSpringBoot.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.stereotype.Service;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Person {

    @Min(value = 0,message = "Your id should be above 0")
    @Max(value = 100,message = "Your id not more then 100")
    private Integer id;

    @NotBlank(message = "Name should have some value")
    @Size(min = 4,max = 6,message = "Your name should be min 4 length and max 6")
    private String name;

    @NotBlank(message = "password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s])\\S{8,}$",
    message = "Invalid Password: contains atleast one lowerCase,UpperCase,Special Character, 8+ size ")
    private String password;

    private Instant createdAt;
    private Instant updatedAt;

    private Boolean isDeleted;
}
