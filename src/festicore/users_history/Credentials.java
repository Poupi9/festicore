package festicore.users_history;

public class Credentials {
    private String login;
    private String passwordHash;

    // Constructeur pour ton code
    public Credentials(String login, String passwordHash) {
        this.login = login;
        this.passwordHash = passwordHash;
    }

    // 1. OBLIGATOIRE : Constructeur vide pour Jackson
    public Credentials() {}

    // 2. OBLIGATOIRE : Getters et Setters avec TES noms exacts
    // Jackson va créer "login" et "passwordHash" dans le JSON
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public boolean checkPassword(String rawPassword) {
        return this.passwordHash != null && this.passwordHash.equals(rawPassword);
    }
}