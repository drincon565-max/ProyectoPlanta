package model;

public class DiseasedPlant extends Plant {

    private final Disease   disease;
    private final Treatment treatment;

    public DiseasedPlant(String species, String family, String origin,
                         Disease disease, Treatment treatment) {
        super(species, family, origin);
        if (disease == null)
            throw new IllegalArgumentException("Una planta enferma debe tener una enfermedad asociada.");
        if (treatment == null)
            throw new IllegalArgumentException("Una planta enferma debe tener un tratamiento asociado.");
        this.disease   = disease;
        this.treatment = treatment;
    }

    public Disease   getDisease()   { return disease;   }
    public Treatment getTreatment() { return treatment; }

    @Override
    public String getStatusDescription() {
        return String.format("⚠ Enfermedad detectada: %s (Severidad: %s)",
                             disease.getName(), disease.getSeverity().getLabel());
    }

    @Override
    public boolean isDiseased() {
        return true;
    }
}
