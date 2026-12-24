package com.shadowinternet.shadowinternet.controller;

import com.shadowinternet.shadowinternet.dto.AnalysisRequest;
import com.shadowinternet.shadowinternet.dto.AnalysisResponse;
import com.shadowinternet.shadowinternet.service.AnalysisService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @GetMapping("/api/analyses")
    public List<AnalysisResponse> getAnalyses() {
        return analysisService.getAnalyses();
    }

    @GetMapping("/api/analyses/{id}")
    public AnalysisResponse getAnalysis(@PathVariable Long id) {
        return analysisService.getAnalysis(id);
    }

    @PostMapping("/api/analyses")
    public AnalysisResponse createAnalysis(@Valid @RequestBody AnalysisRequest request) {
        return analysisService.createAnalysis(request.getDomain());
    }

}
