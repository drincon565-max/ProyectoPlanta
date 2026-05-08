package service;

import model.Plant;

public class AnalysisResult {

    private final Plant   plant;
    private final boolean success;
    private final String  errorMessage;

    public static AnalysisResult success(Plant plant) {
        return new AnalysisResult(plant, true, null);
    }

    public static AnalysisResult failure(String errorMessage) {
        return new AnalysisResult(null, false, errorMessage);
    }

    private AnalysisResult(Plant plant, boolean success, String errorMessage) {
        this.plant        = plant;
        this.success      = success;
        this.errorMessage = errorMessage;
    }

    public Plant   getPlant()        { return plant;        }
    public boolean isSuccess()       { return success;      }
    public String  getErrorMessage() { return errorMessage; }
}
