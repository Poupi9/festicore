package festicore.users_history;

import org.junit.jupiter.api.Test;
import java.util.UUID;


//Test T01
public class UserTest {
    @Test
    public void T01_shouldCreateValidUser() throws Exception{
        // 1. ARRANGE
        UUID id = UUID.randomUUID();
        String name = "Alice";
        String email = "alice@test.com";
        String phone = "0600000000"; // On prépare la donnée ici !

        // 2. ACT
        User user = new User(id, name, email, phone);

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

        System.out.println("T01 Success: User created correctly.");
    }
}