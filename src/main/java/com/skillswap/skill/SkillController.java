package com.skillswap.skill;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/skills")
public class SkillController {
    private final List<Skill> skills = List.of(
        new Skill("Web development", "Technology", "Build responsive websites and bring your ideas to life with HTML, CSS and JavaScript.", "⌘", "Beginner friendly", 128),
        new Skill("Public speaking", "Communication", "Find your voice, structure a talk and speak with confidence in any room.", "◉", "All levels", 86),
        new Skill("Graphic design", "Creative", "Learn the visual basics of color, layout and typography using accessible tools.", "✳", "Beginner friendly", 104),
        new Skill("Video editing", "Creative", "Shape raw clips into clear stories with pacing, transitions and sound.", "▶", "All levels", 73),
        new Skill("Photography", "Creative", "Use light, composition and your camera to capture more intentional images.", "◎", "All levels", 92),
        new Skill("Spanish conversation", "Languages", "Practice everyday Spanish through relaxed, useful conversation.", "Aa", "Beginner friendly", 67),
        new Skill("Excel essentials", "Productivity", "Work confidently with spreadsheets, formulas, sorting and useful charts.", "▦", "Beginner friendly", 81),
        new Skill("Guitar basics", "Music", "Get comfortable with chords, rhythm and the foundations of playing songs.", "♫", "Beginner friendly", 59)
    );

    @GetMapping
    public List<Skill> getSkills() { return skills; }
}
