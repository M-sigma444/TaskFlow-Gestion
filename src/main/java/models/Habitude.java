package models;

import java.util.Date;

public class Habitude {

    private int          idHabitude;
    private String       titreHabitude;
    private String       descriptionDeHabitude;
    private HabitType    typeHabitude;
    private EtatHabitude etatHabitude;
    private Date         date;
    private Utilisateur  assigneA;

    public Habitude(int id, String titre, String description,
                    HabitType type, Date date) {
        this.idHabitude            = id;
        this.titreHabitude         = titre;
        this.descriptionDeHabitude = description;
        this.typeHabitude          = type;
        this.date                  = date;
        this.etatHabitude          = EtatHabitude.A_FAIRE;
    }

    public void creer() {
        this.etatHabitude = EtatHabitude.A_FAIRE;
        System.out.println("[HABITUDE] Créée : " + titreHabitude);
    }

    public void changerEtat(EtatHabitude nouvelEtat) {
        EtatHabitude ancien = this.etatHabitude;
        this.etatHabitude   = nouvelEtat;
        System.out.println("[HABITUDE] '" + titreHabitude
                + "' : " + ancien + " → " + nouvelEtat);
    }

    public void assigner(Utilisateur u) {
        this.assigneA = u;
        u.ajouterHabitude(this);
        System.out.println("[HABITUDE] '" + titreHabitude
                + "' assignée à " + u.getNomUtilisateurs());
    }

    public boolean isEnRetard() {
        return new Date().after(date)
                && etatHabitude != EtatHabitude.TERMINEE;
    }

    public int          getIdHabitude()                    { return idHabitude; }
    public String       getTitreHabitude()                 { return titreHabitude; }
    public void         setTitreHabitude(String t)         { this.titreHabitude = t; }
    public String       getDescriptionDeHabitude()         { return descriptionDeHabitude; }
    public void         setDescriptionDeHabitude(String d) { this.descriptionDeHabitude = d; }
    public HabitType    getTypeHabitude()                  { return typeHabitude; }
    public void         setTypeHabitude(HabitType t)       { this.typeHabitude = t; }
    public EtatHabitude getEtatHabitude()                  { return etatHabitude; }
    public Date         getDate()                          { return date; }
    public void         setDate(Date d)                    { this.date = d; }
    public Utilisateur  getAssigneA()                      { return assigneA; }

    @Override
    public String toString() {
        return "Habitude{id=" + idHabitude
                + ", titre=" + titreHabitude
                + ", état=" + etatHabitude + "}";
    }
}