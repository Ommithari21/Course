package com.skillswap.submission;

import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {
    private final SubmissionRepository repository;
    public SubmissionController(SubmissionRepository repository) { this.repository = repository; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> create(@Valid @RequestBody SubmissionRequest request) {
        var saved = repository.save(new SwapSubmission(request.name().trim(), request.teachSkill().trim(), request.learnSkill().trim()));
        return Map.of("id", saved.getId(), "message", "Your swap profile is ready. Thanks for joining in!");
    }
}
