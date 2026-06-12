package com.tsosm.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class SubmissionRequest {
    @NotBlank @Size(max = 150)
    private String fullName;

    @NotBlank @Email
    private String email;

    @Size(max = 100)
    private String country;

    @Size(max = 100)
    private String city;

    @Size(max = 20)
    private String ageRange;

    @NotBlank @Size(max = 500)
    private String storyTitle;

    @NotBlank
    private String storyContent;

    private String category;

    private String publishPreference = "full";

    private Boolean consentGiven = false;

    private Boolean allowEdits = true;
}
