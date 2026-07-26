package com.github.hienlamdev.recruitpro.Model.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CandidateCreateDTO {
    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5,max = 50, message = "Tên không hợp lệ")
    private String fullName;
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;
    @Min(value = 18,message = "Tuổi phải từ 18 tuổi trở lên")
    private int age;
    @PositiveOrZero(message = "Số năm kinh nghiệm không được là số âm")
    private int yearOfExperience;
}
