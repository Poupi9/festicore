package festicore.users_history;

// Handles security credentials for a user.

public class Credentials {
    private String login;
    private String passwordHash;

    public Credentials(String login, String passwordHash) {
        this.login = login;
        this.passwordHash = passwordHash;
    }

    // Comapre the provided password with the stocked hash.
    // rawPassword: The password entered by the user.
    // return true if the password matches.
    public boolean checkPassword(String rawPassword) {
        return this.passwordHash.equals(rawPassword);
    }

    public String getLogin() {
        return login;
    }
}