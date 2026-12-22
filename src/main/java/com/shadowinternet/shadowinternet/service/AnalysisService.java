package com.shadowinternet.shadowinternet.service;

import com.shadowinternet.shadowinternet.dns.DnsResolver;
import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.dto.AnalysisResponse;
import com.shadowinternet.shadowinternet.http.HttpAnalyzer;
import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.model.Analysis;
import com.shadowinternet.shadowinternet.model.AnalysisStatus;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderDetector;
import com.shadowinternet.shadowinternet.tls.TlsAnalyzer;
import com.shadowinternet.shadowinternet.tls.TlsResult;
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

    private final DnsResolver dnsResolver;
    private final HttpAnalyzer httpAnalyzer;
    private final TlsAnalyzer tlsAnalyzer;
    private final ProviderDetector providerDetector;

    public AnalysisService(DnsResolver dnsResolver, HttpAnalyzer httpAnalyzer, TlsAnalyzer tlsAnalyzer, ProviderDetector providerDetector) {
        this.dnsResolver = dnsResolver;
        this.httpAnalyzer = httpAnalyzer;
        this.tlsAnalyzer = tlsAnalyzer;
        this.providerDetector = providerDetector;
    }

    public AnalysisResponse getAnalysis(Long id) {
        Analysis analysis = analyses.get(id);
        if (analysis == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Analysis not found");
        }
        return new AnalysisResponse(analysis.getId(), analysis.getDomain(), analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt(), analysis.getDnsResult(), analysis.getHttpResult(), analysis.getTlsResult(), analysis.getDetectedProviders());
         }

    public List<AnalysisResponse> getAnalyses(){
        return analyses.values().stream().map(analysis -> new AnalysisResponse(analysis.getId(), analysis.getDomain(),
                analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt(), analysis.getDnsResult(), analysis.getHttpResult(), analysis.getTlsResult(), analysis.getDetectedProviders())).toList();
    }

    public AnalysisResponse createAnalysis(String domain){
        String normalizedDomain = domainUtils.normalizeDomain(domain);

        Analysis existing = analyses.values().stream().filter(analysis ->
                analysis.getDomain().equals(normalizedDomain)).
                findFirst().orElse(null);

        if (existing == null) {

                DnsResult dnsResult = dnsResolver.resolve(normalizedDomain);
                HttpResult httpResult = httpAnalyzer.analyze(normalizedDomain);
                TlsResult tlsResult = tlsAnalyzer.analyze(normalizedDomain);

                List<DetectedProvider> detectedProviders = providerDetector.detect(dnsResult, httpResult, tlsResult);

                Analysis analysis = new Analysis(nextId, normalizedDomain, determineStatus(dnsResult, httpResult, tlsResult), 0, LocalDate.now(), dnsResult, httpResult, tlsResult, detectedProviders);

                analyses.put(analysis.getId(), analysis);
                nextId++;

                return new AnalysisResponse(analysis.getId(), analysis.getDomain(), analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt(), analysis.getDnsResult(), analysis.getHttpResult(), analysis.getTlsResult(), analysis.getDetectedProviders());


        }
        return new AnalysisResponse(existing.getId(), existing.getDomain(), existing.getStatus(), existing.getDependencies(),existing.getAnalyzedAt(), existing.getDnsResult(), existing.getHttpResult(), existing.getTlsResult(), existing.getDetectedProviders());
    }

    private AnalysisStatus determineStatus(DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult) {
        boolean hasResults = (!dnsResult.getAddresses().isEmpty()
                || !dnsResult.getNameServers().isEmpty())
                || (httpResult.getStatusCode() > 0
                || tlsResult.getProtocol() != null);

        boolean hasErrors = !dnsResult.getErrors().isEmpty()
                || !httpResult.getErrors().isEmpty()
                || !tlsResult.getErrors().isEmpty();

        if(hasResults && hasErrors){
            return AnalysisStatus.PARTIAL;
        }
        if(hasResults)
            return AnalysisStatus.COMPLETED;
        if(hasErrors)
            return AnalysisStatus.FAILED;
        return AnalysisStatus.COMPLETED;
    }
}
