package ma.projet.syndic.service;

import ma.projet.syndic.dao.UtilisateurDAO;
import ma.projet.syndic.model.Utilisateur;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;

public class AuthService {

    private final UtilisateurDAO utilisateurDAO;
    // Stocke l'utilisateur actuellement connecté en mémoire
    private static Utilisateur utilisateurConnecte = null;

    public AuthService() {
        this.utilisateurDAO = new UtilisateurDAO();
    }

    /**
     * Authentifie un utilisateur via son identifiant et son mot de passe en clair.
     * Le mot de passe est vérifié par rapport au hash BCrypt stocké en base.
     */
    public boolean authentifier(String identifiant, String motDePasseClair) throws SQLException {
        if (identifiant == null || identifiant.isBlank() || motDePasseClair == null || motDePasseClair.isBlank()) {
            return false;
        }

        Utilisateur user = utilisateurDAO.findByIdentifiant(identifiant);
        if (user == null) {
            return false; // Identifiant inexistant
        }

        // Vérification sécurisée avec BCrypt
        if (BCrypt.checkpw(motDePasseClair, user.getPasswordHash())) {
            utilisateurConnecte = user;
            return true;
        }
        return false;
    }

    /**
     * Hache un mot de passe avec un sel aléatoire (facteur de coût 12).
     */
    public static String hacherMotDePasse(String motDePasseClair) {
        return BCrypt.hashpw(motDePasseClair, BCrypt.gensalt(12));
    }

    public static void deconnecter() {
        utilisateurConnecte = null;
    }

    public static Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    public static boolean estConnecte() {
        return utilisateurConnecte != null;
    }
}
