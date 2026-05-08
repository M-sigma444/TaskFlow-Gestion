import models.*;
import patterns.observer.*;
import patterns.factory.*;
import patterns.singleton.*;
import java.util.Date;

public class TestPatterns {
    public static void main(String[] args) {

        System.out.println("═══ TEST PATTERNS ═══\n");

        // ── Test Singleton ────────────────────
        System.out.println("-- Test Singleton (AppConfig) --");
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();
        assert c1 == c2 : "Singleton: deux instances differentes!";
        assert c1.getAppName().equals("TaskFlow") : "appName incorrect";
        assert c1.getMaxMembresParProgramme() == 10 : "maxMembres incorrect";
        System.out.println("✅ Singleton OK — meme instance: " + (c1 == c2) + "\n");

        // ── Test Factory ──────────────────────
        System.out.println("-- Test Factory (HabitFactory) --");
        Habitude sport = HabitFactory.create(
                HabitType.SPORT, "Marche 30min", new Date()
        );
        assert sport != null : "habitude nulle";
        assert sport.getTitreHabitude().equals("Marche 30min") : "titre incorrect";
        assert sport.getTypeHabitude() == HabitType.SPORT : "type incorrect";
        assert sport.getEtatHabitude() == EtatHabitude.A_FAIRE : "etat initial incorrect";
        assert sport.getDescriptionDeHabitude().contains("Activite physique") : "description incorrecte";

        Habitude lecture = HabitFactory.create(
                HabitType.LECTURE, "Lire 10 pages", new Date()
        );
        assert lecture.getDescriptionDeHabitude().contains("Lecture") : "description lecture incorrecte";
        System.out.println("✅ Factory OK\n");

        // ── Test Observer ─────────────────────
        System.out.println("-- Test Observer (NotificationService) --");
        NotificationService service = new NotificationService();

        Utilisateur sara = new Utilisateur(
                1, "Sara", "sara@tf.ma", "pass", Role.MEMBRE
        );
        Utilisateur youssef = new Utilisateur(
                2, "Youssef", "youssef@tf.ma", "pass", Role.MEMBRE
        );

        // subscribe
        service.subscribe(sara);
        service.subscribe(youssef);
        assert service.getNombreAbonnes() == 2 : "nombre abonnes incorrect";

        // notify
        System.out.println("-- Notification diffusee --");
        service.notifyObservers("Test notification !");

        // unsubscribe
        service.unsubscribe(sara);
        assert service.getNombreAbonnes() == 1 : "desabonnement incorrect";

        // subscribe en double — doit etre ignore
        service.subscribe(youssef);
        assert service.getNombreAbonnes() == 1 : "doublon accepte!";

        System.out.println("✅ Observer OK\n");

        System.out.println("═══ TOUS LES TESTS PATTERNS PASSES ✅ ═══");
    }
}