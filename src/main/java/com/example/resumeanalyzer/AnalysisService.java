package com.example.resumeanalyzer;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AnalysisService {

    // Long inputs can exceed the free API's token limit
    private static final int MAX_RESUME_CHARS = 12_000;
    private static final int MAX_JOB_CHARS = 6_000;

    private final PdfService pdfService;
    private final AiService aiService;
    private final MatchScorer matchScorer;
    private final AnalysisRepository repository;

    public AnalysisService(PdfService pdfService, AiService aiService,
                           MatchScorer matchScorer, AnalysisRepository repository) {
        this.pdfService = pdfService;
        this.aiService = aiService;
        this.matchScorer = matchScorer;
        this.repository = repository;
    }

    public Analysis analyze(MultipartFile resume, String jobDescription) {
        if (jobDescription.isBlank()) {
            throw new InvalidInputException("Please paste a job description.");
        }
        if (jobDescription.length() > MAX_JOB_CHARS) {
            throw new InvalidInputException("Job description is too long (maximum 6000 characters).");
        }
        String text = pdfService.extractText(resume);
        if (text.length() > MAX_RESUME_CHARS) {
            throw new InvalidInputException("Resume is too long. Upload a shorter one (about 3 pages).");
        }

        AiExtraction ai = aiService.extract(text, jobDescription);
        if (ai.jobSkills().isEmpty()) {
            throw new InvalidInputException("No technical skills found in the job description.");
        }

        MatchResult result = matchScorer.score(ai.resumeSkills(), ai.jobSkills());
        return repository.save(new Analysis(resume.getOriginalFilename(), result, ai.suggestions()));
    }

    public List<Analysis> history() {
        return repository.findTop10ByOrderByCreatedAtDesc();
    }
}
