package model;

public class HealthyPlant extends Plant {

    public HealthyPlant(String species, String family, String origin) {
        super(species, family, origin);
    }

    @Override
    public String getStatusDescription() {
        return "✅ La planta luce saludable. No se detectaron enfermedades.";
    }

    @Override
    public boolean isDiseased() {
        return false;
    }
}
