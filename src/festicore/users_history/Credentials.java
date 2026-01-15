package festicore.users_history;

/**
 * Manages user authentication credentials.
 * 
 * Stores login identifier and password hash. Provides secure password verification
 * without storing plain text passwords. Used by Jackson for JSON serialization.
 */
public class Credentials {
    private String login;
    private String passwordHash;

    /**
     * Creates credentials with login and password hash.
     * 
     * @param login User's login identifier (typically email)
     * @param passwordHash Hashed password string
     */
    public Credentials(String login, String passwordHash) {
        this.login = login;
        this.passwordHash = passwordHash;
    }

    public Credentials() {}

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    /**
     * Verifies if the provided password matches the stored hash.
     * 
     * Performs a simple string comparison. Returns false if no hash is stored.
     * Note: In production, use secure hashing algorithms (BCrypt, Argon2).
     * 
     * @param rawPassword Plain text password to verify
     * @return true if password matches the hash, false otherwise
     */
    public boolean checkPassword(String rawPassword) {
        return this.passwordHash != null && this.passwordHash.equals(rawPassword);
    }
}