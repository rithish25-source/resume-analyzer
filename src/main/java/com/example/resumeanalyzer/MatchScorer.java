package com.example.resumeanalyzer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

/** Pure Java scoring: the same skill lists always give the same score. */
@Component
public class MatchScorer {

    private static final Map<String, String> ALIASES = Map.of(
            "js", "javascript",
            "postgres", "postgresql",
            "k8s", "kubernetes",
            "restapis", "restapi",
            "restfulapi", "restapi",
            "restfulapis", "restapi");

    public MatchResult score(List<String> resumeSkills, List<String> jobSkills) {
        Set<String> owned = resumeSkills.stream()
                .map(this::normalize)
                .collect(Collectors.toSet());

        // Remove duplicate job skills but keep their order and original spelling
        Map<String, String> required = new LinkedHashMap<>();
        for (String skill : jobSkills) {
            String key = normalize(skill);
            if (!key.isEmpty()) {
                required.putIfAbsent(key, skill.trim());
            }
        }

        List<String> matched = new ArrayList<>();
        List<String> missing = new ArrayList<>();
        required.forEach((key, label) -> (owned.contains(key) ? matched : missing).add(label));

        int score = required.isEmpty()
                ? 0
                : Math.round(100f * matched.size() / required.size());
        return new MatchResult(score, matched, missing);
    }

    private String normalize(String skill) {
        if (skill == null) {
            return "";
        }
        // "Spring Boot", "spring-boot" and "SpringBoot" all become "springboot"
        String key = skill.toLowerCase(Locale.ROOT).replaceAll("[\\s._-]", "");
        return ALIASES.getOrDefault(key, key);
    }
}
