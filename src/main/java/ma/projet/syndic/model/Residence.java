package ma.projet.syndic.model;

public class Residence {
    private int id;
    private String nom;
    private String adresse;
    private String ville;
    private int totalTantiemes;

    public Residence(int id, String nom, String adresse, String ville, int totalTantiemes) {
        this.id = id;
        this.nom = nom;
        this.adresse = adresse;
        this.ville = ville;
        this.totalTantiemes = totalTantiemes;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }
    public String getVille() { return ville; }
    public int getTotalTantiemes() { return totalTantiemes; }
}
