package models;

import java.util.Date;

public class Administrateur extends Utilisateur {

    private String privileges;

    public Administrateur(int id, String nom, String email,
                          String password, String privileges) {
        super(id, nom, email, password, Role.ADMIN);
        this.privileges = privileges;
    }

    public void gererUtilisateurs() {
        System.out.println("[ADMIN] Gestion des utilisateurs.");
    }

    public Programme creerProgramme(int id, String nom, String desc) {
        Programme p = new Programme(id, nom, desc);
        System.out.println("[ADMIN] Programme créé : " + nom);
        return p;
    }

    public void ajouterMembre(Utilisateur u, Programme p) {
        p.ajouterMembre(u);
    }

    public Tache creerTache(int id, String titre,
                            String desc, Date date) {
        Tache t = new Tache(id, titre, desc, date);
        System.out.println("[ADMIN] Tâche créée : " + titre);
        return t;
    }

    public Habitude creerHabitude(Habitude h) {
        System.out.println("[ADMIN] Habitude créée : "
                + h.getTitreHabitude());
        return h;
    }

    public void modifierProfilUtilisateur(Utilisateur u, Profil p) {
        u.modifierProfil(p);
    }

    public String getPrivileges()         { return privileges; }
    public void   setPrivileges(String p) { this.privileges = p; }

    @Override
    public String toString() {
        return "Administrateur{id=" + getIdUtilisateurs()
                + ", nom=" + getNomUtilisateurs() + "}";
    }
}