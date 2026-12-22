package com.ducat.helloSpringBoot.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.stereotype.Service;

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
}
