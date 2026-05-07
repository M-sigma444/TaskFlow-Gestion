package models;

import java.util.Date;

public class Participation {

    private Date        dateInscription;
    private String      roleDansProgramme;
    private String      statut;
    private Utilisateur utilisateur;
    private Programme   programme;

    public Participation(Utilisateur u, Programme p, String role) {
        this.utilisateur       = u;
        this.programme         = p;
        this.roleDansProgramme = role;
        this.dateInscription   = new Date();
        this.statut            = "ACTIF";
    }

    public void activer() {
        this.statut = "ACTIF";
        System.out.println("[PARTICIPATION] "
                + utilisateur.getNomUtilisateurs()
                + " activé dans " + programme.getNomProgramme());
    }

    public void desactiver() {
        this.statut = "INACTIF";
        System.out.println("[PARTICIPATION] "
                + utilisateur.getNomUtilisateurs()
                + " désactivé de " + programme.getNomProgramme());
    }

    public Date        getDateInscription()           { return dateInscription; }
    public String      getRoleDansProgramme()         { return roleDansProgramme; }
    public void        setRoleDansProgramme(String r) { this.roleDansProgramme = r; }
    public String      getStatut()                    { return statut; }
    public void        setStatut(String s)            { this.statut = s; }
    public Utilisateur getUtilisateur()               { return utilisateur; }
    public Programme   getProgramme()                 { return programme; }

    @Override
    public String toString() {
        return "Participation{user="
                + utilisateur.getNomUtilisateurs()
                + ", prog=" + programme.getNomProgramme()
                + ", statut=" + statut + "}";
    }
}