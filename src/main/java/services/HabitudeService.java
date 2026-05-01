package services;

import models.Habitude;
import java.util.ArrayList;
import java.util.List;

public class HabitudeService {

    private List<Habitude> habitudes = new ArrayList<>();

    public void ajouterHabitude(Habitude h) {
        habitudes.add(h);
    }

    public void afficherHabitudes() {

        for (Habitude h : habitudes) {
            System.out.println(h);
        }
    }
}