package model;

import java.time.LocalDateTime;

public class Epreuve {

    private int idEp;
    private String titre;
    private String annee;
    private String matiere;
    private String fichier;

    private int filiere_id;
    private int niveau_id;
    private int admin_id;

    private LocalDateTime date_ajout;

    public Epreuve() {}

    public Epreuve(String titre,
                   String annee,
                   String matiere,
                   String fichier,
                   int filiereId,
                   int niveauId,
                   int adminId) {

        this.titre = titre;
        this.annee = annee;
        this.matiere = matiere;
        this.fichier = fichier;
        this.filiere_id = filiereId;
        this.niveau_id = niveauId;
        this.admin_id = adminId;
    }

    public String getTitre() {
        return titre;
    }

    public String getMatiere() {
        return matiere;
    }

    public String getAnnee() {
        return annee;
    }

    public String getFichier() {
        return fichier;
    }

    public int getFiliereId() {
        return filiere_id;
    }

    public int getNiveauId() {
        return niveau_id;
    }

    public int getAdminId() {
        return admin_id;
    }
}
