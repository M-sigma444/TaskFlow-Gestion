package models;

public interface IUtilisateur {
    int     getIdUtilisateurs();
    String  getNomUtilisateurs();
    String  getEmail();
    boolean loging(String email, String password);
    void    logout();
    String  method(String type);
}