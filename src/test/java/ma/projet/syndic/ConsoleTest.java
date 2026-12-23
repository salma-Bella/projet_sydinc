package ma.projet.syndic;

import ma.projet.syndic.dao.UtilisateurDAO;
import ma.projet.syndic.model.Utilisateur;
import ma.projet.syndic.service.AuthService;
import org.mindrot.jbcrypt.BCrypt;
import java.math.BigDecimal;

public class ConsoleTest {
    public static void main(String[] args) throws Exception {
        System.out.println("=== TEST CONSOLE DU PROJET SYNDIC ===\n");
        
        // Test 1 : Vérification du hash
        System.out.println("1. TEST AUTHENTIFICATION BCrypt");
        UtilisateurDAO uDAO = new UtilisateurDAO();
        Utilisateur admin = uDAO.findByIdentifiant("admin");
        System.out.println("   Utilisateur trouvé: " + admin.getIdentifiant());
        System.out.println("   Rôle: " + admin.getRole());
        System.out.println("   Password hash en base: " + admin.getPasswordHash().substring(0, 20) + "...");
        
        // Test avec le hash stocké
        boolean checkStored = BCrypt.checkpw("password123", admin.getPasswordHash());
        System.out.println("   Vérif 'password123' vs hash stocké: " + checkStored);
        
        // Test avec un autre mot de passe possible
        boolean checkTest = BCrypt.checkpw("test", admin.getPasswordHash());
        System.out.println("   Vérif 'test' vs hash stocké: " + checkTest);
        System.out.println();
        
        // Test 2 : Calcul des charges
        System.out.println("2. TEST CALCUL DE CHARGES");
        BigDecimal montant = new BigDecimal("120000");
        BigDecimal part = new BigDecimal("5400");
        BigDecimal total = new BigDecimal("1000");
        BigDecimal result = part.multiply(montant).divide(total, 2, BigDecimal.ROUND_HALF_UP);
        System.out.println("   Part d'un lot de 5400 tantièmes: " + result + " DH");
        System.out.println();
        
        // Test 3 : Export CSV
        System.out.println("3. TEST EXPORT CSV");
        java.io.File csvFile = new java.io.File("export_verification.csv");
        try (java.io.FileWriter fw = new java.io.FileWriter(csvFile)) {
            fw.write("test,verification\n");
            fw.write("projet,syndic\n");
        }
        System.out.println("   Fichier CSV créé: " + csvFile.getAbsolutePath());
        System.out.println();
        
        System.out.println("=== TESTS TERMINÉS ===");
    }
}
