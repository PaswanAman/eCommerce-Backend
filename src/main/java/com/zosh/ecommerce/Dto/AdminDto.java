package com.zosh.ecommerce.Dto;

import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class AdminDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String mobileNumber;
    @Email
    private String email;
    private String password;

}
