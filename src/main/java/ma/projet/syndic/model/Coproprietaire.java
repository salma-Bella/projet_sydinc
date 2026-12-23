package ma.projet.syndic.model;

public class Coproprietaire {
    private int id;
    private String cin, nom, prenom, telephone, email, adresse;

    // Constructeur avec tous les champs
    public Coproprietaire(int id, String cin, String nom, String prenom, String telephone, String email, String adresse) {
        this.id = id; this.cin = cin; this.nom = nom; this.prenom = prenom;
        this.telephone = telephone; this.email = email; this.adresse = adresse;
    }

    // Constructeur sans ID (utilisé lors de la récupération de la base de données)
    public Coproprietaire(String cin, String nom, String prenom, String telephone, String email, String adresse) {
        this.cin = cin; this.nom = nom; this.prenom = prenom;
        this.telephone = telephone; this.email = email; this.adresse = adresse;
    }

    // Setter pour l'ID (utilisé lors de la récupération de la base de données)
    public void setId(int id) {
        this.id = id;
    }

    public int getId() { return id; }
    public String getCin() { return cin; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public String getAdresse() { return adresse; }
}