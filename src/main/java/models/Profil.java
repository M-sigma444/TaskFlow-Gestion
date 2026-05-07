package models;

public class Profil {
    private int    idProfil;
    private String nomProfil;
    private String email;
    private String photo;

    public Profil(int idProfil, String nomProfil,
                  String email, String photo) {
        this.idProfil  = idProfil;
        this.nomProfil = nomProfil;
        this.email     = email;
        this.photo     = photo;
    }

    public int    getIdProfil()           { return idProfil; }
    public String getNomProfil()          { return nomProfil; }
    public void   setNomProfil(String n)  { this.nomProfil = n; }
    public String getEmail()              { return email; }
    public void   setEmail(String e)      { this.email = e; }
    public String getPhoto()              { return photo; }
    public void   setPhoto(String p)      { this.photo = p; }

    @Override
    public String toString() {
        return "Profil{id=" + idProfil + ", nom=" + nomProfil + "}";
    }
}