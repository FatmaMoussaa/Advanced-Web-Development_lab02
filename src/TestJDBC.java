
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TestJDBC {

    private static final String URL =
            "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "");

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con =
                         DriverManager.getConnection(URL, USER, PASSWORD)) {

                System.out.println("Connexion reussie !");
                System.out.println("\nListe de tous les etudiants :");

                try (Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery("SELECT * FROM students")) {

                    while (rs.next()) {
                        System.out.println(
                                rs.getInt("id") + " | " +
                                        rs.getString("name") + " | " +
                                        rs.getString("section") + " | " +
                                        rs.getDouble("grade")
                        );
                    }
                }
                System.out.println("\nEtudiants de la section GL :");

                String sql = "SELECT * FROM students WHERE section = ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, "GL");

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("id") + " | " +
                                            rs.getString("name") + " | " +
                                            rs.getString("section") + " | " +
                                            rs.getDouble("grade")
                            );
                        }
                    }
                }

                String insert = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(insert)) {
                    ps.setString(1, "Nour");
                    ps.setString(2, "GL");
                    ps.setDouble(3, 13.5);

                    int rows = ps.executeUpdate();
                    System.out.println("INSERT : " + rows + " ligne(s) affectee(s)");
                }

                String update = "UPDATE students SET grade = ? WHERE name = ?";

                try (PreparedStatement ps = con.prepareStatement(update)) {
                    ps.setDouble(1, 16.0);
                    ps.setString(2, "Nour");

                    int rows = ps.executeUpdate();
                    System.out.println("UPDATE : " + rows + " ligne(s) affectee(s)");
                }

                String delete = "DELETE FROM students WHERE name = ?";

                try (PreparedStatement ps = con.prepareStatement(delete)) {
                    ps.setString(1, "Nour");

                    int rows = ps.executeUpdate();
                    System.out.println("DELETE : " + rows + " ligne(s) affectee(s)");
                }

                System.out.println("\nContenu final de la table :");

                try (Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery("SELECT * FROM students")) {

                    while (rs.next()) {
                        System.out.println(
                                rs.getInt("id") + " | " +
                                        rs.getString("name") + " | " +
                                        rs.getString("section") + " | " +
                                        rs.getDouble("grade")
                        );
                    }
                }

            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
