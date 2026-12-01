package com.example.resumeanalyzer;

import java.util.List;

public record MatchResult(int score, List<String> matched, List<String> missing) {
}
