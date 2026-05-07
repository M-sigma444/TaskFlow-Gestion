package utils;

import models.*;
import java.util.ArrayList;
import java.util.List;

public class FilterUtils {

  
// Filtrer par état
    public static List<Habitude> parEtat(List<Habitude> liste,
                                          EtatHabitude etat) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : liste)
            if (h.getEtatHabitude() == etat) res.add(h);
        return res;
    }

 // Filtrer par type
    public static List<Habitude> parType(List<Habitude> liste,
                                          HabitType type) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : liste)
            if (h.getTypeHabitude() == type) res.add(h);
        return res;
    }


    // Filtrer les habitudes en retard
    public static List<Habitude> enRetard(List<Habitude> liste) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : liste)
            if (h.isEnRetard()) res.add(h);
        return res;
    }

    //  Filtrer par utilisateur     
    public static List<Habitude> parUtilisateur(
            List<Habitude> liste, Utilisateur u) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : liste)
            if (h.getAssigneA() != null
                && h.getAssigneA().getIdUtilisateurs()
                   == u.getIdUtilisateurs())
                res.add(h);
        return res;
    }
}