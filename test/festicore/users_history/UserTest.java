package festicore.users_history;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.UUID;
import festicore.users_history.User;

public class UserTest {

    @Test
    public void T01_shouldCreateValidUser() {
        // 1. ARRANGE (On prépare les données)
        UUID id = UUID.randomUUID();
        String name = "Geoffrey";
        String email = "geoffrey@test.com";

        // 2. ACT (On exécute la méthode à tester)
        User user = new User(id, name, email, "0600000000");

        // 3. ASSERT (On vérifie le résultat avec des "Affirmations")
        assertEquals(name, user.getFullName(), "Le nom doit correspondre");
        assertEquals(email, user.getEmail(), "L'email doit correspondre");
        assertNotNull(user.getId(), "L'ID ne doit pas être nul");
    }
}