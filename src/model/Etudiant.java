package model;

public class Etudiant {

    private int idEtu;
    private String nomEtu;
    private String emailEtu;
    private String mot_de_passe;
    private String telephone;
    private String matricule;
    private int filiere_id;

    public Etudiant() {}

    public Etudiant(String nomEtu, String emailEtu,
                     String motDePasse,
                     String telephone,
                     String matricule,
                     int filiereId) {

        this.nomEtu = nomEtu;
        this.emailEtu = emailEtu;
        this.mot_de_passe = motDePasse;
        this.telephone = telephone;
        this.matricule = matricule;
        this.filiere_id = filiere_id;
    }

    public String getNomEtu() {
        return nomEtu;
    }

    public String getEmailEtu() {
        return emailEtu;
    }

    public String getMotDePasse() {
        return mot_de_passe;
    }

    public int getFiliereId() {
        return filiere_id;
    }
    public String getTelephone() {
        return telephone;
    }

    public String getMatricule() {
        return matricule;
    }
}
