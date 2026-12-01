package com.example.resumeanalyzer;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/analyses")
public class AnalysisController {

    private final AnalysisService service;

    public AnalysisController(AnalysisService service) {
        this.service = service;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Analysis analyze(@RequestParam("resume") MultipartFile resume,
                            @RequestParam("jobDescription") String jobDescription) {
        return service.analyze(resume, jobDescription);
    }

    @GetMapping
    public List<Analysis> history() {
        return service.history();
    }
}
