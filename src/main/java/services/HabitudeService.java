package services;

import models.*;
import patterns.factory.HabitFactory;
import patterns.observer.NotificationService;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HabitudeService {

    private List<Habitude>      habitudes    = new ArrayList<>();
    private NotificationService notifService;

    public HabitudeService(NotificationService notifService) {
        this.notifService = notifService;
    }

    public Habitude creerHabitude(HabitType type,
                                   String titre, Date date) {
        Habitude h = HabitFactory.create(type, titre, date);
        habitudes.add(h);
        return h;
    }

    public void assignerHabitude(Habitude h, Utilisateur membre) {
        h.assigner(membre);
        notifService.notifyObservers(
            "Habitude '" + h.getTitreHabitude()
            + "' assignée à " + membre.getNomUtilisateurs()
        );
    }

    public void changerEtat(Habitude h, EtatHabitude etat) {
        h.changerEtat(etat);
        if (etat == EtatHabitude.TERMINEE)
            notifService.notifyObservers(
                "'" + h.getTitreHabitude() + "' est terminée !"
            );
    }

    public List<Habitude> filtrerParEtat(EtatHabitude etat) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : habitudes)
            if (h.getEtatHabitude() == etat) res.add(h);
        return res;
    }

    public List<Habitude> filtrerParType(HabitType type) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : habitudes)
            if (h.getTypeHabitude() == type) res.add(h);
        return res;
    }

    public List<Habitude> filtrerParUtilisateur(Utilisateur u) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : habitudes)
            if (h.getAssigneA() != null
                && h.getAssigneA().getIdUtilisateurs()
                   == u.getIdUtilisateurs())
                res.add(h);
        return res;
    }

    public void supprimerHabitude(Habitude h) {
        habitudes.remove(h);
        System.out.println("[SERVICE] Supprimée : "
            + h.getTitreHabitude());
    }

    public List<Habitude> getToutesHabitudes() { return habitudes; }
}