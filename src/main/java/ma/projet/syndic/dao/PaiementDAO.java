package ma.projet.syndic.dao;

import ma.projet.syndic.model.Paiement;
import java.sql.*;
import java.math.BigDecimal;

public class PaiementDAO {
    // Transaction pour le paiement + imputation
    public void effectuerPaiement(Paiement p, int appelFondId) throws SQLException {
        Connection conn = DBConnection.getConnection();
        try {
            conn.setAutoCommit(false); // Début de la transaction

            // 1. Enregistrer le paiement
            String sqlPaiement = "INSERT INTO paiement (lot_id, montant, date_paiement, mode_paiement) VALUES (?, ?, ?, ?)";
            PreparedStatement stmtP = conn.prepareStatement(sqlPaiement, Statement.RETURN_GENERATED_KEYS);
            stmtP.setInt(1, p.getLotId());
            stmtP.setBigDecimal(2, p.getMontant());
            stmtP.setDate(3, Date.valueOf(p.getDatePaiement()));
            stmtP.setString(4, p.getModePaiement().name());
            stmtP.executeUpdate();

            // 2. Enregistrer l'imputation
            ResultSet rs = stmtP.getGeneratedKeys();
            if (rs.next()) {
                int paiementId = rs.getInt(1);
                String sqlImp = "INSERT INTO imputation (paiement_id, appel_fond_id, montant_impute) VALUES (?, ?, ?)";
                PreparedStatement stmtI = conn.prepareStatement(sqlImp);
                stmtI.setInt(1, paiementId);
                stmtI.setInt(2, appelFondId);
                stmtI.setBigDecimal(3, p.getMontant());
                stmtI.executeUpdate();
            }

            conn.commit(); // Validation transaction
        } catch (SQLException e) {
            conn.rollback(); // Annulation en cas d'erreur
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
