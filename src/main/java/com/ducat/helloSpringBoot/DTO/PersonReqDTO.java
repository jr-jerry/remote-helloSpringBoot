package com.ducat.helloSpringBoot.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonReqDTO {
    private Integer id;
    private String name;
    private String password;
}
