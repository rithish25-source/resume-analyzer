package com.example.resumeanalyzer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class MatchScorerTest {

    private final MatchScorer scorer = new MatchScorer();

    @Test
    void ignoresCaseSpacesAndAliases() {
        MatchResult result = scorer.score(
                List.of("spring-boot", "JS"),
                List.of("Spring Boot", "JavaScript"));

        assertEquals(100, result.score());
    }

    @Test
    void listsMissingSkills() {
        MatchResult result = scorer.score(
                List.of("Java"),
                List.of("Java", "Docker", "SQL"));

        assertEquals(33, result.score());
        assertEquals(List.of("Docker", "SQL"), result.missing());
    }

    @Test
    void countsDuplicateJobSkillsOnce() {
        MatchResult result = scorer.score(
                List.of("Java"),
                List.of("Java", "java", "SQL"));

        assertEquals(50, result.score());
    }

    @Test
    void doesNotTreatJavaAsJavaScript() {
        MatchResult result = scorer.score(List.of("Java"), List.of("JavaScript"));

        assertEquals(0, result.score());
    }
}
