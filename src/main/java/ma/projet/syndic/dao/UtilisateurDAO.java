package ma.projet.syndic.dao;

import ma.projet.syndic.model.Utilisateur;
import java.sql.*;

public class UtilisateurDAO {

    public Utilisateur findByIdentifiant(String identifiant) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE identifiant = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, identifiant);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Utilisateur(
                        rs.getInt("id"),
                        rs.getString("identifiant"),
                        rs.getString("password_hash"),
                        Utilisateur.Role.valueOf(rs.getString("role"))
                    );
                }
            }
        }
        return null;
    }
}
