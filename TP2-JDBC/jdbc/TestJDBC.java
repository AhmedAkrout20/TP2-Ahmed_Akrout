import java.sql.*;

public class TestJDBC {
    static final String URL  = "jdbc:mysql://localhost:3306/isimm_lab2";
    static final String USER = "lab2";
    static final String PASS = "lab2pass";

    public static void main(String[] args) {
        // 1) Chargement du driver (optionnel depuis JDBC 4, fait ici explicitement)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver MySQL charge.");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver introuvable : " + e.getMessage());
            return;
        }

        // try-with-resources : Connection fermee automatiquement
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            DatabaseMetaData md = conn.getMetaData();
            System.out.println("Connexion etablie -> " + md.getDatabaseProductName() + " " + md.getDatabaseProductVersion());

            // 2) Statement + SELECT *
            System.out.println("\n=== 2) SELECT * FROM students (Statement) ===");
            afficherTous(conn);

            // 3) PreparedStatement avec parametre
            System.out.println("\n=== 3) Section GL (PreparedStatement) ===");
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM students WHERE section = ?")) {
                ps.setString(1, "GL");
                try (ResultSet rs = ps.executeQuery()) { afficher(rs); }
            }

            // 4) INSERT / UPDATE / DELETE
            System.out.println("\n=== 4) INSERT / UPDATE / DELETE (executeUpdate) ===");
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)")) {
                ps.setString(1, "Ahmed"); ps.setString(2, "GL"); ps.setDouble(3, 16.0);
                System.out.println("INSERT (Ahmed, GL, 16.0)  -> lignes affectees : " + ps.executeUpdate());
            }
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE students SET grade = ? WHERE name = ?")) {
                ps.setDouble(1, 13.5); ps.setString(2, "Sarra");
                System.out.println("UPDATE (Sarra -> 13.5)    -> lignes affectees : " + ps.executeUpdate());
            }
            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM students WHERE name = ?")) {
                ps.setString(1, "Youssef");
                System.out.println("DELETE (Youssef)          -> lignes affectees : " + ps.executeUpdate());
            }

            // 5) Verification finale
            System.out.println("\n=== 5) Contenu final de la table ===");
            afficherTous(conn);

        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            System.err.println("SQLState = " + e.getSQLState() + " | Code = " + e.getErrorCode());
        }
        System.out.println("\nRessources fermees (ResultSet, Statement, Connection).");
    }

    static void afficherTous(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            afficher(rs);
        }
    }

    static void afficher(ResultSet rs) throws SQLException {
        System.out.printf("%-4s %-10s %-8s %s%n", "ID", "NAME", "SECTION", "GRADE");
        while (rs.next()) {
            System.out.printf("%-4d %-10s %-8s %.1f%n",
                rs.getInt("id"), rs.getString("name"), rs.getString("section"), rs.getDouble("grade"));
        }
    }
}
