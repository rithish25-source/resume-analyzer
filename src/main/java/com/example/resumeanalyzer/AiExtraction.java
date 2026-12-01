package com.example.resumeanalyzer;

import java.util.List;

/** The structured answer we ask the AI to return. */
public record AiExtraction(List<String> resumeSkills,
                           List<String> jobSkills,
                           List<String> suggestions) {

    public AiExtraction {
        resumeSkills = resumeSkills == null ? List.of() : resumeSkills;
        jobSkills = jobSkills == null ? List.of() : jobSkills;
        suggestions = suggestions == null ? List.of() : suggestions;
    }
}
