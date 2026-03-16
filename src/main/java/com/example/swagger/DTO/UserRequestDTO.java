package com.example.swagger.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDTO {

    @Schema(description = "사용자 이름", example = "chonaeun")//swagger에서 사용하는 친절하게 알려주는 어노테이션임
    private String name;

    @Schema(description = "사용자 이메일", example = "chonaeun@example.com")
    private String email;
}
