package com.shadowinternet.shadowinternet.service;

import com.shadowinternet.shadowinternet.dto.AnalysisResponse;
import com.shadowinternet.shadowinternet.model.Analysis;
import com.shadowinternet.shadowinternet.util.DomainUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalysisService {
    private final Map<Long, Analysis> analyses = new HashMap<>();
    private Long nextId = 1L;
    private final DomainUtils domainUtils = new DomainUtils();

    public AnalysisResponse getAnalysis(Long id) {
        Analysis analysis = analyses.get(id);
        if (analysis == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Analysis not found");
        }
        return new AnalysisResponse(analysis.getId(), analysis.getDomain(), analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt());
         }

    public List<AnalysisResponse> getAnalyses(){
        return analyses.values().stream().map(analysis -> new AnalysisResponse(analysis.getId(), analysis.getDomain(),
                analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt())).toList();
    }

    public AnalysisResponse createAnalysis(String domain){
        String normalizedDomain = domainUtils.normalizeDomain(domain);

        Analysis existing = analyses.values().stream().filter(analysis ->
                analysis.getDomain().equals(normalizedDomain)).
                findFirst().orElse(null);

        if (existing == null) {
            Analysis analysis = new Analysis(nextId, normalizedDomain, "PENDING", 0, LocalDate.now());

            analyses.put(analysis.getId(), analysis);
            nextId++;
            return new AnalysisResponse(analysis.getId(), analysis.getDomain(),analysis.getStatus(),analysis.getDependencies(), analysis.getAnalyzedAt());

        }
        return new AnalysisResponse(existing.getId(), existing.getDomain(), existing.getStatus(), existing.getDependencies(),existing.getAnalyzedAt());
    }
}
