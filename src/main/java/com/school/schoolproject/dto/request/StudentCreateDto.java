package com.school.schoolproject.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentCreateDto {
    private String name;
    private String family;
    private String nationalCode;
    private String studentCode;
    private String address;
}
