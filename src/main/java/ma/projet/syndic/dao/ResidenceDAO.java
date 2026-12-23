package ma.projet.syndic.dao;

import ma.projet.syndic.model.Residence;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResidenceDAO {

    public List<Residence> findAll() throws SQLException {
        List<Residence> residences = new ArrayList<>();
        String sql = "SELECT * FROM residence";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                residences.add(new Residence(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("adresse"),
                    rs.getString("ville"),
                    rs.getInt("total_tantiemes")
                ));
            }
        }
        return residences;
    }

    public void save(Residence res) throws SQLException {
        String sql = "INSERT INTO residence (nom, adresse, ville, total_tantiemes) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, res.getNom());
            stmt.setString(2, res.getAdresse());
            stmt.setString(3, res.getVille());
            stmt.setInt(4, res.getTotalTantiemes());
            stmt.executeUpdate();
        }
    }
}
