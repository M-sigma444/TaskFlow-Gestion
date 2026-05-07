package services;

import models.*;
import patterns.observer.NotificationService;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurService {

    private List<Utilisateur>   utilisateurs = new ArrayList<>();
    private NotificationService notifService;

    public UtilisateurService(NotificationService notifService) {
        this.notifService = notifService;
    }

    public void inscrire(Utilisateur u) {
        utilisateurs.add(u);
        notifService.subscribe(u);
        System.out.println("[SERVICE] Inscrit : "
            + u.getNomUtilisateurs());
    }

    public Utilisateur connecter(String email, String password) {
        for (Utilisateur u : utilisateurs)
            if (u.loging(email, password)) return u;
        System.out.println("[SERVICE] Connexion échouée : " + email);
        return null;
    }

    public void supprimer(Utilisateur u) {
        utilisateurs.remove(u);
        notifService.unsubscribe(u);
        System.out.println("[SERVICE] Supprimé : "
            + u.getNomUtilisateurs());
    }

    public Utilisateur trouverParId(int id) {
        for (Utilisateur u : utilisateurs)
            if (u.getIdUtilisateurs() == id) return u;
        return null;
    }

    public Utilisateur trouverParEmail(String email) {
        for (Utilisateur u : utilisateurs)
            if (u.getEmail().equals(email)) return u;
        return null;
    }

    public List<Utilisateur> getTousUtilisateurs() {
        return utilisateurs;
    }
}