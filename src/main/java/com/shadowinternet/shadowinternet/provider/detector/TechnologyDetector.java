package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.provider.DetectedProvider;

import java.util.List;

public interface TechnologyDetector {
    List<DetectedProvider> detect(DetectionContext context);
}
