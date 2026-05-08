import models.*;
import java.util.Date;

public class TestModels {
    public static void main(String[] args) {

        System.out.println("═══ TEST MODELS ═══\n");

        // ── Test Utilisateur ──────────────────
        System.out.println("-- Test Utilisateur --");
        Utilisateur u = new Utilisateur(
                1, "Sara", "sara@tf.ma", "pass123", Role.MEMBRE
        );
        System.out.println(u);
        assert u.getIdUtilisateurs() == 1   : "id incorrect";
        assert u.getRole() == Role.MEMBRE   : "role incorrect";
        assert u.loging("sara@tf.ma", "pass123") : "login echoue";
        assert !u.loging("sara@tf.ma", "wrong")  : "login aurait du echouer";
        System.out.println("✅ Utilisateur OK\n");

        // ── Test Profil ───────────────────────
        System.out.println("-- Test Profil --");
        Profil p = new Profil(1, "Sara Pro", "sara@tf.ma", "photo.jpg");
        u.modifierProfil(p);
        assert u.getProfil().getNomProfil().equals("Sara Pro") : "profil incorrect";
        System.out.println("✅ Profil OK\n");

        // ── Test Habitude ─────────────────────
        System.out.println("-- Test Habitude --");
        Habitude h = new Habitude(
                1, "Marche 30min", "Sport quotidien",
                HabitType.SPORT, new Date()
        );
        h.creer();
        assert h.getEtatHabitude() == EtatHabitude.A_FAIRE : "etat initial incorrect";
        h.changerEtat(EtatHabitude.EN_COURS);
        assert h.getEtatHabitude() == EtatHabitude.EN_COURS : "etat incorrect";
        h.assigner(u);
        assert h.getAssigneA().getIdUtilisateurs() == 1 : "assignation incorrecte";
        System.out.println("✅ Habitude OK\n");

        // ── Test Note ─────────────────────────
        System.out.println("-- Test Note --");
        Note n = new Note(1, "Faire 30 minutes");
        assert n.getContenu().equals("Faire 30 minutes") : "contenu incorrect";
        n.setContenu("Faire 45 minutes");
        assert n.getContenu().equals("Faire 45 minutes") : "modification incorrecte";
        System.out.println("✅ Note OK\n");

        // ── Test Tache ────────────────────────
        System.out.println("-- Test Tache --");
        Tache t = new Tache(1, "Sport", "Activite physique", new Date());
        t.ajouterNote(n);
        assert t.getNotes().size() == 1 : "note non ajoutee";
        t.supprimerNote(n);
        assert t.getNotes().size() == 0 : "note non supprimee";
        System.out.println("✅ Tache OK\n");

        // ── Test Programme ────────────────────
        System.out.println("-- Test Programme --");
        Programme prog = new Programme(1, "Bien-etre", "Objectifs sante");
        prog.ajouterMembre(u);
        assert prog.getMembres().size() == 1 : "membre non ajoute";
        prog.supprimerMembre(u);
        assert prog.getMembres().size() == 0 : "membre non supprime";
        System.out.println("✅ Programme OK\n");

        // ── Test Notification ─────────────────
        System.out.println("-- Test Notification --");
        Utilisateur dest = new Utilisateur(
                2, "Youssef", "youssef@tf.ma", "pass456", Role.MEMBRE
        );
        Notification notif = new Notification(
                1, "ASSIGNATION", "Habitude assignee !", dest
        );
        assert notif.getMessage().equals("Habitude assignee !") : "message incorrect";
        notif.afficher();
        System.out.println("✅ Notification OK\n");

        System.out.println("═══ TOUS LES TESTS MODELS PASSES ✅ ═══");
    }
}