package models;

import java.util.Date;

public class Notification {

    private int idNotification;
    private String typeNotification;
    private String message;
    private Date date;

    public Notification(int idNotification,
                        String typeNotification,
                        String message,
                        Date date) {

        this.idNotification = idNotification;
        this.typeNotification = typeNotification;
        this.message = message;
        this.date = date;
    }

    public void envoyer() {
        System.out.println("Notification envoyée");
    }

    public void afficher() {
        System.out.println(message);
    }
}