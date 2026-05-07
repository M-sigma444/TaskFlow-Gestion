package models;

import java.util.Date;

public class Notification {

    private int         idNotification;
    private String      typeNotification;
    private String      message;
    private Date        date;
    private Utilisateur destinataire;

    public Notification(int id, String type,
                        String message, Utilisateur dest) {
        this.idNotification   = id;
        this.typeNotification = type;
        this.message          = message;
        this.destinataire     = dest;
        this.date             = new Date();
    }

    public void envoyer() {
        System.out.println("[ENVOI → "
                + destinataire.getNomUtilisateurs()
                + "] " + typeNotification + " : " + message);
        destinataire.update(message);
    }

    public void afficher() {
        System.out.println("┌─── Notification ──────────────");
        System.out.println("│ Pour    : "
                + destinataire.getNomUtilisateurs());
        System.out.println("│ Type    : " + typeNotification);
        System.out.println("│ Message : " + message);
        System.out.println("│ Date    : " + date);
        System.out.println("└───────────────────────────────");
    }

    public int         getIdNotification()   { return idNotification; }
    public String      getTypeNotification() { return typeNotification; }
    public String      getMessage()          { return message; }
    public Date        getDate()             { return date; }
    public Utilisateur getDestinataire()     { return destinataire; }

    @Override
    public String toString() {
        return "Notification{id=" + idNotification
                + ", type=" + typeNotification + "}";
    }
}