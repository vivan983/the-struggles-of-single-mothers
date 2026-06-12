package com.tsosm.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ContactMessageRequest {
    @NotBlank @Size(max = 150)
    private String fullName;

    @NotBlank @Email
    private String email;

    @NotBlank @Size(max = 500)
    private String subject;

    @NotBlank
    private String message;
}
