package model;

public abstract class Plant {
    private final String species;
    private final String family;
    private final String origin;

    protected Plant(String species, String family, String origin) {
        if (species == null || species.isBlank())
            throw new IllegalArgumentException("La especie no puede estar vacía.");
        this.species = species;
        this.family  = family;
        this.origin  = origin;
    }

    public String getSpecies() { return species; }
    public String getFamily()  { return family;  }
    public String getOrigin()  { return origin;  }

    public abstract String getStatusDescription();
    public abstract boolean isDiseased();

    @Override
    public String toString() {
        return String.format("Plant{species='%s', family='%s', diseased=%b}",
                             species, family, isDiseased());
    }
}