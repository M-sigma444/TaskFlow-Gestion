package models;

import java.util.ArrayList;
import java.util.List;

public class Programme {

    private int idProgramme;
    private String descriptionProgramme;
    private String nomProgramme;

    private List<Utilisateur> membres;

    public Programme(int idProgramme,
                     String descriptionProgramme,
                     String nomProgramme) {

        this.idProgramme = idProgramme;
        this.descriptionProgramme = descriptionProgramme;
        this.nomProgramme = nomProgramme;

        membres = new ArrayList<>();
    }

    public void ajouterMembre(Utilisateur u) {
        membres.add(u);
    }

    public List<Utilisateur> getMembres() {
        return membres;
    }
}