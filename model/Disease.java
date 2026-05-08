package model;

public class Disease {

    public enum SeverityLevel {
        LOW   ("Baja ✓",  "green"),
        MEDIUM("Media ⚡", "yellow"),
        HIGH  ("Alta ⚠",  "red");

        private final String label;
        private final String colorKey;

        SeverityLevel(String label, String colorKey) {
            this.label    = label;
            this.colorKey = colorKey;
        }

        public String getLabel()    { return label;    }
        public String getColorKey() { return colorKey; }
    }

    private final String        name;
    private final String        description;
    private final SeverityLevel severity;

    public Disease(String name, String description, SeverityLevel severity) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("El nombre de la enfermedad no puede estar vacío.");
        this.name        = name;
        this.description = description;
        this.severity    = severity;
    }

    public String        getName()        { return name;        }
    public String        getDescription() { return description; }
    public SeverityLevel getSeverity()    { return severity;    }

    @Override
    public String toString() {
        return String.format("Disease{name='%s', severity=%s}", name, severity.getLabel());
    }
}
