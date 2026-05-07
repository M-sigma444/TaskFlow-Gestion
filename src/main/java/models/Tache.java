package models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Tache {

    private int    idTache;
    private String titreTache;
    private String discriptionTache;
    private Date   dateTache;
    private List<Note> notes = new ArrayList<>();

    public Tache(int id, String titre, String desc, Date date) {
        this.idTache          = id;
        this.titreTache       = titre;
        this.discriptionTache = desc;
        this.dateTache        = date;
    }

    public List<Note> getNotes() { return notes; }

    public void ajouterNote(Note n) {
        notes.add(n);
        System.out.println("[TACHE] Note ajoutée à : " + titreTache);
    }

    public void supprimerNote(Note n) {
        notes.remove(n);
        System.out.println("[TACHE] Note supprimée de : " + titreTache);
    }

    public int    getIdTache()                  { return idTache; }
    public String getTitreTache()               { return titreTache; }
    public void   setTitreTache(String t)       { this.titreTache = t; }
    public String getDiscriptionTache()         { return discriptionTache; }
    public void   setDiscriptionTache(String d) { this.discriptionTache = d; }
    public Date   getDateTache()                { return dateTache; }
    public void   setDateTache(Date d)          { this.dateTache = d; }

    @Override
    public String toString() {
        return "Tache{id=" + idTache + ", titre=" + titreTache + "}";
    }
}