package com.skillswap.submission;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "swap_submissions")
public class SwapSubmission {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(max = 80)
    private String name;
    @NotBlank @Size(max = 100)
    private String teachSkill;
    @NotBlank @Size(max = 100)
    private String learnSkill;

    protected SwapSubmission() {}
    public SwapSubmission(String name, String teachSkill, String learnSkill) {
        this.name = name; this.teachSkill = teachSkill; this.learnSkill = learnSkill;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTeachSkill() { return teachSkill; }
    public String getLearnSkill() { return learnSkill; }
}
