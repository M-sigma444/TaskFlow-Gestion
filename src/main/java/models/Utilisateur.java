package models;

import patterns.observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class Utilisateur implements IUtilisateur, Observer {

    private int    idUtilisateurs;
    private String nomUtilisateurs;
    private String email;
    private String password;
    private Role   role;
    private Profil profil;
    private List<Habitude> habitudes = new ArrayList<>();

    public Utilisateur(int id, String nom, String email,
                       String password, Role role) {
        this.idUtilisateurs  = id;
        this.nomUtilisateurs = nom;
        this.email           = email;
        this.password        = password;
        this.role            = role;
    }

    @Override
    public boolean loging(String email, String password) {
        boolean ok = this.email.equals(email)
                && this.password.equals(password);
        System.out.println(ok
                ? "[LOGIN] Bienvenue " + nomUtilisateurs
                : "[LOGIN] Échec pour " + email);
        return ok;
    }

    @Override
    public void logout() {
        System.out.println("[LOGOUT] " + nomUtilisateurs + " déconnecté.");
    }

    @Override
    public String method(String type) {
        return "[" + nomUtilisateurs + "] action : " + type;
    }

    public List<Habitude> rechercherHabitudes(String motCle) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : habitudes)
            if (h.getTitreHabitude().toLowerCase()
                    .contains(motCle.toLowerCase()))
                res.add(h);
        System.out.println("[RECHERCHE] " + res.size()
                + " résultat(s) pour : " + motCle);
        return res;
    }

    public void modifierProfil(Profil p) {
        this.profil = p;
        System.out.println("[PROFIL] Mis à jour → " + p.getNomProfil());
    }

    public List<Habitude> filtrerHabitudes(EtatHabitude etat) {
        List<Habitude> res = new ArrayList<>();
        for (Habitude h : habitudes)
            if (h.getEtatHabitude() == etat) res.add(h);
        System.out.println("[FILTRE] " + res.size()
                + " habitude(s) : " + etat);
        return res;
    }

    public void recevoirNotification(Notification notif) {
        System.out.println("[NOTIF → " + nomUtilisateurs
                + "] " + notif.getMessage());
        notif.afficher();
    }

    @Override
    public void update(String message) {
        System.out.println("[NOTIF AUTO → "
                + nomUtilisateurs + "] " + message);
    }

    @Override public int    getIdUtilisateurs()       { return idUtilisateurs; }
    @Override public String getNomUtilisateurs()      { return nomUtilisateurs; }
    @Override public String getEmail()                { return email; }
    public void   setNomUtilisateurs(String n)        { this.nomUtilisateurs = n; }
    public void   setEmail(String e)                  { this.email = e; }
    public void   setPassword(String p)               { this.password = p; }
    public Role   getRole()                           { return role; }
    public void   setRole(Role r)                     { this.role = r; }
    public Profil getProfil()                         { return profil; }
    public void   setProfil(Profil p)                 { this.profil = p; }
    public void   ajouterHabitude(Habitude h)         { habitudes.add(h); }
    public List<Habitude> getHabitudes()              { return habitudes; }

    @Override
    public String toString() {
        return "Utilisateur{id=" + idUtilisateurs
                + ", nom=" + nomUtilisateurs
                + ", role=" + role + "}";
    }
}
