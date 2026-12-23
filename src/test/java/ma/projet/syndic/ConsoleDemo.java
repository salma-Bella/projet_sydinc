package ma.projet.syndic;

import ma.projet.syndic.model.*;
import ma.projet.syndic.service.*;
import org.mindrot.jbcrypt.BCrypt;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

/**
 * Test console de démonstration de l'application Syndic.
 * Méne la démonstration sans base de données réelle.
 */
public class ConsoleDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   DÉMONSTRATION CONSOLE - APPLICATION SYNDIC");
        System.out.println("   (Sans base de données réelle)");
        System.out.println("=".repeat(60) + "\n");

        // ============================================
        // 1. AUTHENTIFICATION
        // ============================================
        System.out.println("1. AUTHENTIFICATION (BCrypt)");
        System.out.println("-".repeat(40));

        // Hachage du mot de passe
        String passwordHash = BCrypt.hashpw("admin123", BCrypt.gensalt(12));
        System.out.println("   Mot de passe 'admin123' haché:");
        System.out.println("   " + passwordHash.substring(0, 30) + "...");

        // Vérification du mot de passe
        boolean isPasswordValid = BCrypt.checkpw("admin123", passwordHash);
        System.out.println("\n   Vérification BCrypt: " + (isPasswordValid ? "✓ OK" : "✗ ÉCHEC"));
        System.out.println("   Mot de passe 'wrong': " + (BCrypt.checkpw("wrong", passwordHash) ? "✗ OK" : "✓ REFUSÉ"));

        // ============================================
        // 2. CALCUL DES PARTS (TANTIÈMES)
        // ============================================
        System.out.println("\n2. RÉPARTITION DES CHARGES (TANTIÈMES)");
        System.out.println("-".repeat(40));

        CalculService calcService = new CalculService();

        // Cas 1: Répartition simple
        List<Lot> lots1 = List.of(
            new Lot(1, 101, 0, new BigDecimal("50.00"), 40, 100),
            new Lot(1, 102, 1, new BigDecimal("60.00"), 60, 100)
        );

        Map<Lot, BigDecimal> result1 = calcService.repartirCharges(
            new BigDecimal("100.00"), lots1, 100);

        System.out.println("   Budget: 100 DH | Total tantièmes: 100");
        result1.forEach((lot, part) ->
            System.out.println("   → Lot " + lot.getNumero() + " (" + lot.getTantiemes() + " t): " + part + " DH"));

        // Cas 2: Cas d'arrondi (ex: 100 DH entre 3 lots égaux)
        List<Lot> lots2 = List.of(
            new Lot(2, 101, 0, null, 33, 100),
            new Lot(2, 102, 1, null, 33, 100),
            new Lot(2, 103, 2, null, 34, 100)  // Reçoit l'écart
        );

        Map<Lot, BigDecimal> result2 = calcService.repartirCharges(
            new BigDecimal("100.00"), lots2, 100);

        System.out.println("\n   Cas limite - 3 lots avec égalité:");
        result2.forEach((lot, part) ->
            System.out.println("   → Lot " + lot.getNumero() + " (" + lot.getTantiemes() + " t): " + part + " DH"));

        // ============================================
        // 3. PÉNALTÉS
        // ============================================
        System.out.println("\n3. CALCUL DES PÉNALTÉS");
        System.out.println("-".repeat(40));

        PenaliteService penaliteService = new PenaliteService();
        Echéance echéance = new Echéance(1, 100, new BigDecimal("1350.00"), LocalDate.of(2024, 1, 31));
        BigDecimal penalite = penaliteService.calculerPenalite(echéance, LocalDate.of(2024, 6, 30));

        System.out.println("   Échéance: 1 350,00 DH (31/01/2024)");
        System.out.println("   Date de calcul: 30/06/2024 (5 mois de retard)");
        System.out.println("   Pénalité calculée: " + penalite + " DH");
        System.out.println("   Nouveau montant: " + new BigDecimal("1350.00").add(penalite) + " DH");

        // ============================================
        // 4. RAPPORTS
        // ============================================
        System.out.println("\n4. EXPORTS DE RAPPORTS");
        System.out.println("-".repeat(40));

        RapportService rapportService = new RapportService();

        // Export CSV
        List<String[]> csvData = List.of(
            new String[]{"Date", "Type", "Montant"},
            new String[]{"2024-12-01", "Paiement", "1350.00"},
            new String[]{"2024-12-15", "Dépense", "2500.00"}
        );
        rapportService.exporterCSV(csvData, "export_test.csv");
        System.out.println("   ✓ Export CSV généré: export_test.csv");

        // Export PDF
        List<String> pdfLines = List.of(
            "Rapport de trésorerie - Décembre 2024",
            "Solde initial: 50 000,00 DH",
            "Total paiements: 15 000,00 DH",
            "Total dépenses: 10 000,00 DH",
            "Solde final: 55 000,00 DH"
        );
        rapportService.exporterPDF("Rapport de trésorerie Déc. 2024", pdfLines, "rapport_test.pdf");
        System.out.println("   ✓ Export PDF généré: rapport_test.pdf");

        // ============================================
        // 5. MISSION DE LA BASE DE DONNÉES
        // ============================================
        System.out.println("\n5. CONFIGURATION BASE DE DONNÉES");
        System.out.println("-".repeat(40));
        System.out.println("   MySQL doit être configuré avec:");
        System.out.println("   - Base de données: syndic_db");
        System.out.println("   - Utilisateur: root");
        System.out.println("   - Mot de passe: (vide)");
        System.out.println("\n   Commandes pour créer la base:");
        System.out.println("   mysql -u root < schema.sql");
        System.out.println("   mysql -u root < seed.sql");

        // ============================================
        // RÉSULTATS FINaux
        // ============================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   TOUS LES SERVICES METRICS DÉMONTRÉS AVEC SUCCÈS");
        System.out.println("   L'APPLICATION EST PRÊTE À ÉTRE LANCÉE");
        System.out.println("=".repeat(60) + "\n");
    }
}