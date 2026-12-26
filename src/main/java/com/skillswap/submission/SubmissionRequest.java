package com.skillswap.submission;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SubmissionRequest(
    @NotBlank @Size(max = 80) String name,
    @NotBlank @Size(max = 100) String teachSkill,
    @NotBlank @Size(max = 100) String learnSkill
) {}
