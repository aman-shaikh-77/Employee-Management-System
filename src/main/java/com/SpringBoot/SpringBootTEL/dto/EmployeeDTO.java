package com.SpringBoot.SpringBootTEL.dto;

import com.SpringBoot.SpringBootTEL.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long id;
    @NotNull(message = "Required Field")
    private String name;
    @Email(message = "Pass a valid Email")
    private String email;
    @Max(value = 80)
    @Min(value = 18)
    private Integer age;

    @NotBlank
//    @Pattern(regexp = "^(ADMIN|USER)$",message = "Role of Employee can be Admin or User")
    @EmployeeRoleValidation
    private String role;

    @Positive(message = "Salary should be Positive")
    @Digits(integer = 6,fraction = 2,message = "Salary Form : XXXXXX.YY")
    @DecimalMax(value = "100000.99")
    @DecimalMin(value = "100.48")
    private Integer salary;

    @PastOrPresent(message = "Date Should Not Be In FUTURE")
    private LocalDate dateOfJoining;
    @JsonProperty("isActive")

    @AssertTrue

    private Boolean isActive;

}