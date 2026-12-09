package com.shadowinternet.shadowinternet.service;

import com.shadowinternet.shadowinternet.dns.DnsResolver;
import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.dto.AnalysisResponse;
import com.shadowinternet.shadowinternet.model.Analysis;
import com.shadowinternet.shadowinternet.model.AnalysisStatus;
import com.shadowinternet.shadowinternet.util.DomainUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.net.InetAddress;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalysisService {
    private final Map<Long, Analysis> analyses = new HashMap<>();
    private Long nextId = 1L;
    private final DomainUtils domainUtils = new DomainUtils();
    private final DnsResolver dnsResolver;

    public AnalysisService(DnsResolver dnsResolver) {
        this.dnsResolver = dnsResolver;
    }

    public AnalysisResponse getAnalysis(Long id) {
        Analysis analysis = analyses.get(id);
        if (analysis == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Analysis not found");
        }
        return new AnalysisResponse(analysis.getId(), analysis.getDomain(), analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt(), analysis.getIpAddresses(), analysis.getNameServers(), analysis.getErrors());
         }

    public List<AnalysisResponse> getAnalyses(){
        return analyses.values().stream().map(analysis -> new AnalysisResponse(analysis.getId(), analysis.getDomain(),
                analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt(), analysis.getIpAddresses(), analysis.getNameServers(), analysis.getErrors())).toList();
    }

    public AnalysisResponse createAnalysis(String domain){
        String normalizedDomain = domainUtils.normalizeDomain(domain);

        Analysis existing = analyses.values().stream().filter(analysis ->
                analysis.getDomain().equals(normalizedDomain)).
                findFirst().orElse(null);

        if (existing == null) {

                DnsResult dnsResult = dnsResolver.resolve(normalizedDomain);
                List<String> ipAddresses = Arrays.stream(dnsResult.getAddresses()).map(InetAddress::getHostAddress).toList();

                Analysis analysis = new Analysis(nextId, normalizedDomain, determineStatus(dnsResult), 0, LocalDate.now(), ipAddresses, dnsResult.getNameServers(), dnsResult.getErrors());

                analyses.put(analysis.getId(), analysis);
                nextId++;

                return new AnalysisResponse(analysis.getId(), analysis.getDomain(), analysis.getStatus(), analysis.getDependencies(), analysis.getAnalyzedAt(), analysis.getIpAddresses(), analysis.getNameServers(), analysis.getErrors());


        }
        return new AnalysisResponse(existing.getId(), existing.getDomain(), existing.getStatus(), existing.getDependencies(),existing.getAnalyzedAt(), existing.getIpAddresses(), existing.getNameServers(),existing.getErrors());
    }

    private AnalysisStatus determineStatus(DnsResult dnsResult) {
        boolean hasResults = dnsResult.getAddresses().length > 0 || !dnsResult.getNameServers().isEmpty();
        boolean hasErrors = !dnsResult.getErrors().isEmpty();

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
