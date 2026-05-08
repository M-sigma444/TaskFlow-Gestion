
import models.*;
import patterns.observer.NotificationService;
import services.*;
import java.util.Date;
import java.util.List;

public class TestServices {
    public static void main(String[] args) {

        System.out.println("═══ TEST SERVICES ═══\n");

        NotificationService notifService = new NotificationService();

        // ── Test UtilisateurService ───────────
        System.out.println("-- Test UtilisateurService --");
        UtilisateurService userService =
                new UtilisateurService(notifService);

        Utilisateur sara = new Utilisateur(
                1, "Sara", "sara@tf.ma", "pass123", Role.MEMBRE
        );
        Utilisateur youssef = new Utilisateur(
                2, "Youssef", "youssef@tf.ma", "pass456", Role.MEMBRE
        );

        userService.inscrire(sara);
        userService.inscrire(youssef);
        assert userService.getTousUtilisateurs().size() == 2 : "inscription incorrecte";
        assert notifService.getNombreAbonnes() == 2 : "abonnement auto incorrect";

        // connexion correcte
        Utilisateur connecte = userService.connecter("sara@tf.ma", "pass123");
        assert connecte != null : "connexion echouee";
        assert connecte.getNomUtilisateurs().equals("Sara") : "mauvais utilisateur";

        // connexion incorrecte
        Utilisateur echoue = userService.connecter("sara@tf.ma", "mauvais");
        assert echoue == null : "connexion aurait du echouer";

        // trouver par id
        Utilisateur trouve = userService.trouverParId(2);
        assert trouve != null : "utilisateur non trouve";
        assert trouve.getNomUtilisateurs().equals("Youssef") : "mauvais utilisateur";

        // supprimer
        userService.supprimer(sara);
        assert userService.getTousUtilisateurs().size() == 1 : "suppression incorrecte";
        assert notifService.getNombreAbonnes() == 1 : "desabonnement auto incorrect";
        System.out.println("✅ UtilisateurService OK\n");

        // ── Test ProgrammeService ─────────────
        System.out.println("-- Test ProgrammeService --");
        ProgrammeService progService = new ProgrammeService();

        Programme prog = progService.creerProgramme(
                1, "Bien-etre 2026", "Objectifs sante"
        );
        assert prog != null : "programme non cree";
        assert progService.getTousProgrammes().size() == 1 : "programme non enregistre";

        progService.ajouterMembre(prog, youssef);
        assert prog.getMembres().size() == 1 : "membre non ajoute";

        Programme trouve2 = progService.trouverParId(1);
        assert trouve2 != null : "programme non trouve";
        System.out.println("✅ ProgrammeService OK\n");

        // ── Test HabitudeService ──────────────
        System.out.println("-- Test HabitudeService --");
        HabitudeService habService =
                new HabitudeService(notifService);

        Habitude sport = habService.creerHabitude(
                HabitType.SPORT, "Marche 30min", new Date()
        );
        assert sport != null : "habitude non creee";
        assert habService.getToutesHabitudes().size() == 1 : "habitude non enregistree";

        // assigner + notification auto (Observer)
        habService.assignerHabitude(sport, youssef);
        assert sport.getAssigneA() != null : "assignation incorrecte";

        // changer etat
        habService.changerEtat(sport, EtatHabitude.EN_COURS);
        assert sport.getEtatHabitude() == EtatHabitude.EN_COURS : "etat incorrect";

        habService.changerEtat(sport, EtatHabitude.TERMINEE);
        assert sport.getEtatHabitude() == EtatHabitude.TERMINEE : "etat final incorrect";

        // filtrer
        List<models.Habitude> terminees =
                habService.filtrerParEtat(EtatHabitude.TERMINEE);
        assert terminees.size() == 1 : "filtre etat incorrect";

        List<models.Habitude> parType =
                habService.filtrerParType(HabitType.SPORT);
        assert parType.size() == 1 : "filtre type incorrect";

        List<models.Habitude> parUser =
                habService.filtrerParUtilisateur(youssef);
        assert parUser.size() == 1 : "filtre utilisateur incorrect";
        System.out.println("✅ HabitudeService OK\n");

        System.out.println("═══ TOUS LES TESTS SERVICES PASSES ✅ ═══");
    }
}