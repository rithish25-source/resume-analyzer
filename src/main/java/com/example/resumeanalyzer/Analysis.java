package com.example.resumeanalyzer;

import java.time.Instant;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/** One saved result. The resume text itself is not stored. */
@Entity
public class Analysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private int score;

    @Convert(converter = StringListConverter.class)
    @Column(length = 4000)
    private List<String> matchedSkills;

    @Convert(converter = StringListConverter.class)
    @Column(length = 4000)
    private List<String> missingSkills;

    @Convert(converter = StringListConverter.class)
    @Column(length = 8000)
    private List<String> suggestions;

    private Instant createdAt;

    protected Analysis() {
        // required by JPA
    }

    public Analysis(String fileName, MatchResult result, List<String> suggestions) {
        this.fileName = fileName;
        this.score = result.score();
        this.matchedSkills = result.matched();
        this.missingSkills = result.missing();
        this.suggestions = suggestions;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getFileName() { return fileName; }
    public int getScore() { return score; }
    public List<String> getMatchedSkills() { return matchedSkills; }
    public List<String> getMissingSkills() { return missingSkills; }
    public List<String> getSuggestions() { return suggestions; }
    public Instant getCreatedAt() { return createdAt; }
}
