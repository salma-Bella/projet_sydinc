package ma.projet.syndic.dao;

import ma.projet.syndic.model.Coproprietaire;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoproprietaireDAO {
    public void save(Coproprietaire c) throws SQLException {
        String sql = "INSERT INTO coproprietaire (cin, nom, prenom, telephone, email, adresse) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getCin());
            stmt.setString(2, c.getNom());
            stmt.setString(3, c.getPrenom());
            stmt.setString(4, c.getTelephone());
            stmt.setString(5, c.getEmail());
            stmt.setString(6, c.getAdresse());
            stmt.executeUpdate();
        }
    }

    public List<Coproprietaire> findAll() throws SQLException {
        List<Coproprietaire> list = new ArrayList<>();
        String sql = "SELECT * FROM coproprietaire";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Coproprietaire c = new Coproprietaire(
                    rs.getString("cin"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("telephone"),
                    rs.getString("email"),
                    rs.getString("adresse")
                );
                c.setId(rs.getInt("id"));
                list.add(c);
            }
        }
        return list;
    }
}
