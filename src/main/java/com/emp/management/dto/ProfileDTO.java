    package com.emp.management.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDTO {

    private String address;

    private String phone;
    private String dob;

    private String gender;
}