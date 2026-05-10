package services;

import models.*;
import patterns.singleton.AppConfig;
import java.util.ArrayList;
import java.util.List;

public class  ProgrammeService {

    private List<Programme> programmes = new ArrayList<>();

    public Programme creerProgramme(int id,
                                     String nom, String desc) {
        Programme p = new Programme(id, nom, desc);
        programmes.add(p);
        System.out.println("[SERVICE] Programme créé : " + nom);
        return p;
    }

    public void ajouterMembre(Programme prog, Utilisateur u) {
        int max = AppConfig.getInstance()
                           .getMaxMembresParProgramme();
        if (prog.getMembres().size() >= max) {
            System.out.println("[SERVICE] Limite atteinte ("
                + max + " membres) : " + prog.getNomProgramme());
            return;
        }
        prog.ajouterMembre(u);
    }

    public void ajouterTache(Programme prog, Tache t) {
        prog.ajouterTache(t);
    }

    public void supprimerProgramme(Programme prog) {
        programmes.remove(prog);
        System.out.println("[SERVICE] Supprimé : "
            + prog.getNomProgramme());
    }

    public Programme trouverParId(int id) {
        for (Programme p : programmes)
            if (p.getIdProgramme() == id) return p;
        return null;
    }

    public List<Programme> getTousProgrammes() { return programmes; }
}