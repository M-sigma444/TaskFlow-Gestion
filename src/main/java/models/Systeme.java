package models;

import java.util.ArrayList;
import java.util.List;

public class Systeme {

    private List<Notification> historique = new ArrayList<>();

    public void notifier(Notification notification) {
        notification.envoyer();
        historique.add(notification);
        System.out.println("[SYSTÈME] Total : "
                + historique.size() + " notification(s)");
    }

    public void gererDonnees() {
        System.out.println("[SYSTÈME] "
                + historique.size() + " notification(s) en mémoire.");
    }

    public List<Notification> getHistorique() { return historique; }
}