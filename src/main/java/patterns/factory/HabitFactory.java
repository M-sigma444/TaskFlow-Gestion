package patterns.factory;

import models.*;
import java.util.Date;
import java.util.UUID;

public class HabitFactory {

    public static Habitude create(HabitType type,
                                   String titre, Date date) {
        int    id   = Math.abs(UUID.randomUUID().hashCode());
        String desc = buildDescription(type, titre);
        Habitude h  = new Habitude(id, titre, desc, type, date);
        h.creer();
        return h;
    }

    private static String buildDescription(HabitType type,
                                            String titre) {
        switch (type) {
            case SPORT:     return "Activité physique : "    + titre;
            case LECTURE:   return "Lecture quotidienne : "  + titre;
            case NUTRITION: return "Habitude alimentaire : " + titre;
            case SOMMEIL:   return "Routine de sommeil : "   + titre;
            default:        return titre;
        }
    }
}

