package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Treatment {

    private final String       summary;
    private final List<String> steps;

    public Treatment(String summary, List<String> steps) {
        this.summary = summary;
        this.steps   = new ArrayList<>(steps);
    }

    public String       getSummary() { return summary; }
    public List<String> getSteps()   { return Collections.unmodifiableList(steps); }

    public String getFormattedSteps() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < steps.size(); i++) {
            sb.append(i + 1).append(". ").append(steps.get(i));
            if (i < steps.size() - 1) sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("Treatment{steps=%d}", steps.size());
    }
}
