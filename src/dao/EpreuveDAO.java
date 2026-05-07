package dao;

import model.Epreuve;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EpreuveDAO {

    public static boolean ajouter(Epreuve epreuve) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO epreuve " +
                    "(titre,annee,matiere,fichier," +
                    "filiere_id,niveau_id,admin_id)" +
                    "VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, epreuve.getTitre());
            ps.setString(2, epreuve.getAnnee());
            ps.setString(3, epreuve.getMatiere());
            ps.setString(4, epreuve.getFichier());

            ps.setInt(5, epreuve.getFiliereId());
            ps.setInt(6, epreuve.getNiveauId());
            ps.setInt(7, epreuve.getAdminId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public static ArrayList<Epreuve> afficherToutes() {

        ArrayList<Epreuve> liste =
                new ArrayList<>();

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT * FROM epreuve";

            ResultSet rs =
                    con.createStatement()
                            .executeQuery(sql);

            while(rs.next()) {

                Epreuve e = new Epreuve(
                        rs.getString("titre"),
                        rs.getString("annee"),
                        rs.getString("matiere"),
                        rs.getString("fichier"),
                        rs.getInt("filiere_id"),
                        rs.getInt("niveau_id"),
                        rs.getInt("admin_id")
                );

                liste.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
}