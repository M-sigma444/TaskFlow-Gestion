package models;

import java.util.ArrayList;
import java.util.List;

public class Utilisateur {

    private String role;
    private List<Habitude> habitudes;

    public Utilisateur(String role) {
        this.role = role;
        this.habitudes = new ArrayList<>();
    }

    public void rechercherHabitudes() {
        System.out.println("Recherche des habitudes...");
    }

    public void modifierProfil() {
        System.out.println("Profil modifié");
    }

    public void filtrerHabitudes() {
        System.out.println("Filtrage des habitudes...");
    }

    public void recevoirNotification() {
        System.out.println("Nouvelle notification !");
    }

    public void ajouterHabitude(Habitude h) {
        habitudes.add(h);
    }

    public List<Habitude> getHabitudes() {
        return habitudes;
    }
}