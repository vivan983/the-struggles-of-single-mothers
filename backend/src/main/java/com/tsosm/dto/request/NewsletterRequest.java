package com.tsosm.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class NewsletterRequest {
    @NotBlank @Email
    private String email;

    @Size(max = 150)
    private String name;
}
