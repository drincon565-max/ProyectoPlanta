package service;

import java.io.File;

public interface PlantAnalyzer {
    AnalysisResult analyze(File imageFile);
    String getServiceName();
}
