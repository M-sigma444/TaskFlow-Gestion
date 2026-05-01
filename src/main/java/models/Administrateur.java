package models;

public class Administrateur {

    private String privileges;

    public Administrateur(String privileges) {
        this.privileges = privileges;
    }

    public void gererUtilisateurs() {
        System.out.println("Gestion des utilisateurs");
    }

    public void creerProgramme() {
        System.out.println("Programme créé");
    }

    public void ajouterMembre() {
        System.out.println("Membre ajouté");
    }

    public void creerTache() {
        System.out.println("Tâche créée");
    }

    public void modifierProfilUtilisateur() {
        System.out.println("Profil utilisateur modifié");
    }

    public void creerHabitude() {
        System.out.println("Habitude créée");
    }
}