package spring_validation.dto;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

    @NotNull(message = "Username should not be null.")
    private String name;

    @Email(message = "invalid email address")
    private String email;

    @Pattern(regexp = "^\\d{10}$", message = "invalid mobile number entered.")
    private String mobile;

    private String gender;

    @Min(18)
    @Max(60)
    private int age;

    @NotBlank
    private String nationality;
}
