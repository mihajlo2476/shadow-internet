package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CmsDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        HttpResult httpResult = context.getHttpResult();

        String linkHeader = getHeader(httpResult, "Link");

        if (linkHeader != null && linkHeader.toLowerCase().contains("wp-json")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "WordPress", ProviderCategory.CMS,
                    "HTTP Link Header: " + linkHeader, 0.95
            ));
        }

        return detectedProviders;
    }
}
