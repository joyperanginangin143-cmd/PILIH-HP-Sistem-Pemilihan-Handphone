package model;

public enum Kebutuhan {
    GAMING("Gaming"),
    FOTOGRAFI_KONTEN("Fotografi & Pembuatan Konten"),
    HARIAN("Kebutuhan Dasar Harian");

    private final String label;
    Kebutuhan(String label) { this.label = label; }
    public String getLabel() { return label; }
    
    @Override 
    public String toString() { return label; }
}