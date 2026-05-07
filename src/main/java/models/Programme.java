package models;

import java.util.ArrayList;
import java.util.List;

public class Programme {

    private int    idProgramme;
    private String nomProgramme;
    private String descriptionProgramme;
    private List<Utilisateur> membres = new ArrayList<>();
    private List<Tache>       taches  = new ArrayList<>();

    public Programme(int id, String nom, String desc) {
        this.idProgramme          = id;
        this.nomProgramme         = nom;
        this.descriptionProgramme = desc;
    }

    public List<Utilisateur> getMembres() { return membres; }

    public void ajouterMembre(Utilisateur u) {
        membres.add(u);
        System.out.println("[PROGRAMME] " + u.getNomUtilisateurs()
                + " ajouté à : " + nomProgramme);
    }

    public void supprimerMembre(Utilisateur u) {
        membres.remove(u);
        System.out.println("[PROGRAMME] " + u.getNomUtilisateurs()
                + " retiré de : " + nomProgramme);
    }

    public void ajouterTache(Tache t) {
        taches.add(t);
        System.out.println("[PROGRAMME] Tâche '"
                + t.getTitreTache() + "' ajoutée.");
    }

    public int    getIdProgramme()                  { return idProgramme; }
    public String getNomProgramme()                 { return nomProgramme; }
    public void   setNomProgramme(String n)         { this.nomProgramme = n; }
    public String getDescriptionProgramme()         { return descriptionProgramme; }
    public void   setDescriptionProgramme(String d) { this.descriptionProgramme = d; }
    public List<Tache> getTaches()                  { return taches; }

    @Override
    public String toString() {
        return "Programme{id=" + idProgramme
                + ", nom=" + nomProgramme + "}";
    }
}