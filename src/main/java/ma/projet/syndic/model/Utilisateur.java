package ma.projet.syndic.model;

public class Utilisateur {
    private int id;
    private String identifiant;
    private String passwordHash;
    private Role role;

    public enum Role {
        ADMIN,
        GESTIONNAIRE,
        PRESIDENT
    }

    public Utilisateur(int id, String identifiant, String passwordHash, Role role) {
        this.id = id;
        this.identifiant = identifiant;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public int getId() { return id; }
    public String getIdentifiant() { return identifiant; }
    public String getPasswordHash() { return passwordHash; }
    public Role getRole() { return role; }

    public boolean estAdmin() { return role == Role.ADMIN; }
    public boolean estGestionnaire() { return role == Role.GESTIONNAIRE; }
    public boolean estPresident() { return role == Role.PRESIDENT; }
}
