package ma.projet.syndic;

import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public class ResetPassword {
    public static void main(String[] args) throws Exception {
        // Génère le hash pour "password123"
        String hash = BCrypt.hashpw("password123", BCrypt.gensalt(12));
        System.out.println("Nouveau hash BCrypt: " + hash);
        
        // Met à jour la base
        String sql = "UPDATE utilisateur SET password_hash = ? WHERE identifiant = 'admin'";
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/syndic_db", "root", "");
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, hash);
            int updated = stmt.executeUpdate();
            System.out.println("Mise à jour: " + updated + " ligne(s)");
        }
    }
}
