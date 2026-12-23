package ma.projet.syndic.dao;

import java.math.BigDecimal;
import java.sql.*;

public class CompteDAO {
    public BigDecimal getTotalSolde() throws SQLException {
        String sql = "SELECT SUM(solde) FROM compte";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                BigDecimal solde = rs.getBigDecimal(1);
                return solde != null ? solde : BigDecimal.ZERO;
            }
        }
        return BigDecimal.ZERO;
    }
}
