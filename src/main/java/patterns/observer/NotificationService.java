package patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class NotificationService implements Observable {

    private List<Observer> observers = new ArrayList<>();

    @Override
    public void subscribe(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
            System.out.println("[NotifService] Abonné ajouté. Total : "
                    + observers.size());
        }
    }

    @Override
    public void unsubscribe(Observer o) {
        observers.remove(o);
        System.out.println("[NotifService] Abonné retiré. Total : "
                + observers.size());
    }

    @Override
    public void notifyObservers(String message) {
        System.out.println("[NotifService] Diffusion → "
                + observers.size() + " abonné(s)");
        for (Observer o : observers)
            o.update(message);
    }

    public int getNombreAbonnes() { return observers.size(); }
}