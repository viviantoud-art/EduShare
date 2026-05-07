package dao;

import model.Etudiant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EtudiantDAO {

    public static boolean inscrire(Etudiant etudiant) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO etudiant " +
                    "(nomEtu,emailEtu,mot_de_passe," +
                    "telephone,matricule,filiere_id)" +
                    "VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, etudiant.getNomEtu());
            ps.setString(2, etudiant.getEmailEtu());
            ps.setString(3, etudiant.getMotDePasse());
            ps.setString(4, etudiant.getTelephone());
            ps.setString(5, etudiant.getMatricule());
            ps.setInt(6, etudiant.getFiliereId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public static Etudiant connexion(
            String email,
            String motDePasse) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT * FROM etudiant " +
                    "WHERE emailEtu=? " +
                    "AND mot_de_passe=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, motDePasse);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                Etudiant e = new Etudiant();

                return e;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}