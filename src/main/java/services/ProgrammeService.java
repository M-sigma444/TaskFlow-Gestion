package services;

import models.Programme;
import java.util.ArrayList;
import java.util.List;

public class ProgrammeService {

    private List<Programme> programmes = new ArrayList<>();

    public void ajouterProgramme(Programme p) {
        programmes.add(p);
    }

    public List<Programme> getProgrammes() {
        return programmes;
    }
}