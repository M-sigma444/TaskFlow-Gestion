package models;

public class Note {

    private int    idNote;
    private String contenu;

    public Note(int idNote, String contenu) {
        this.idNote  = idNote;
        this.contenu = contenu;
    }

    public void   setContenu(String c) {
        this.contenu = c;
        System.out.println("[NOTE] Contenu mis à jour.");
    }
    public String getContenu() { return contenu; }
    public int    getIdNote()  { return idNote; }

    @Override
    public String toString() {
        return "Note{id=" + idNote + ", contenu=" + contenu + "}";
    }
}