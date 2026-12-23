package ma.projet.syndic.service;

import ma.projet.syndic.model.Utilisateur;

public class AuthorizationService {

    /**
     * Vérifie si l'utilisateur actuellement connecté a l'un des rôles autorisés.
     */
    public static boolean aLeDroit(Utilisateur.Role... rolesAutorises) {
        Utilisateur user = AuthService.getUtilisateurConnecte();
        if (user == null) {
            return false;
        }

        for (Utilisateur.Role role : rolesAutorises) {
            if (user.getRole() == role) {
                return true;
            }
        }
        return false;
    }

    /**
     * Lance une exception de sécurité si l'utilisateur n'a pas les droits requis.
     */
    public static void verifierDroit(Utilisateur.Role... rolesAutorises) {
        if (!aLeDroit(rolesAutorises)) {
            throw new SecurityException("Accès refusé : vous ne possédez pas les permissions nécessaires.");
        }
    }
}
