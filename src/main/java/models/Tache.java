package models;

import java.util.Date;

public class Tache {

    private int idTache;
    private String titreTache;
    private String descriptionTache;
    private Date dateTache;

    public Tache(int idTache, String titreTache,
                 String descriptionTache,
                 Date dateTache) {

        this.idTache = idTache;
        this.titreTache = titreTache;
        this.descriptionTache = descriptionTache;
        this.dateTache = dateTache;
    }

    public void getNotes() {
        System.out.println("Récupération des notes...");
    }
}