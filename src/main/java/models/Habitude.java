package models;

public class Habitude {

    private int idHabitude;
    private String titreHabitude;
    private String descriptionDeHabitude;
    private String typeHabitude;
    private String etatHabitude;

    public Habitude(int idHabitude, String titreHabitude,
                    String descriptionDeHabitude,
                    String typeHabitude,
                    String etatHabitude) {

        this.idHabitude = idHabitude;
        this.titreHabitude = titreHabitude;
        this.descriptionDeHabitude = descriptionDeHabitude;
        this.typeHabitude = typeHabitude;
        this.etatHabitude = etatHabitude;
    }

    public void creer() {
        System.out.println("Habitude créée");
    }

    public void changerEtat(String etat) {
        this.etatHabitude = etat;
    }

    public void assigner() {
        System.out.println("Habitude assignée");
    }
}