package world.inclub.account.application.service.impl.account;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import world.inclub.account.domain.model.UserClient;

public class AccountServiceImplTest {
    @Test
    void testUserClientCreation() {
        UserClient user = new UserClient();
        user.setUserclientid(1L);
        user.setFirstname("Juan");
        user.setLastname("Perez");
        user.setEmail("juan.perez@email.com");
        assertEquals(1L, user.getUserclientid());
        assertEquals("Juan", user.getFirstname());
        assertEquals("Perez", user.getLastname());
        assertEquals("juan.perez@email.com", user.getEmail());
    }
}
