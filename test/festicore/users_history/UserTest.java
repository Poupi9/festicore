package festicore.users_history;

import org.junit.jupiter.api.Test;
import java.util.UUID;


//Test T01 & T02

public class UserTest {

    //Test T01

    @Test
    public void T01_shouldCreateValidUser() throws Exception{
        // 1. ARRANGE
        UUID id = UUID.randomUUID();
        String name = "Alice";
        String email = "alice@test.com";
        String phone = "0600000000";
        String password = "SecretPassword123";

        // 2. ACT
        User user = new User(id, name, email, phone, password);

        // 3. ASSERT
        if (!user.getFullName().equals(name)) {
            throw new Exception("T01 FAILED: Name mismatch! Expected: " + name + ", Got: " + user.getFullName());
        }
        if (!user.getEmail().equals(email)) {
            throw new Exception("T01 FAILED: Email mismatch! Expected: " + email + ", Got: " + user.getEmail());
        }
        if (!user.getPhone().equals(phone)) {
            throw new Exception("T01 FAILED: Phone mismatch! Expected: " + phone + ", Got: " + user.getPhone());
        }
        if (!user.authenticate(password)){
            throw new Exception("T01 FAILED: User was created but authentication failed");
        }

        System.out.println("T01 Success: User created correctly.");
    }

    //T02

    @Test
    public void T02_shouldRejectInvalidPassword() throws Exception {
        // 1. ARRANGE
        UUID id = UUID.randomUUID();
        String correctPassword = "AliceSecretPassword";
        User alice = new User(id, "Alice", "alice@test.com", "0600000000", correctPassword);

        String wrongPassword = "badPassword123";

        // 2. ACT
        boolean isLoginSuccessful = alice.authenticate(wrongPassword);

        // 3. ASSERT
        if (isLoginSuccessful) {
            throw new Exception("T02 FAILED: Access was granted despite using a wrong password!");
        }

        // Optional: Check if the "Connected" state is still null/false
        // if (alice.isConnected()) { throw new Exception("T02 FAILED: User is marked as connected but shouldn't be."); }

        System.out.println("✅ T02 Success: System correctly rejected the invalid password.");
    }
}