package cohort_65.java.forumservice.post.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CommentTest {


    @Test
    void getDateCreated() {
        LocalDateTime before = LocalDateTime.now().minusSeconds(2);
        Comment c = new Comment("user", "message");
        LocalDateTime after = LocalDateTime.now().plusSeconds(2);

        assertNotNull(c.getDateCreated());
        assertTrue(!c.getDateCreated().isBefore(before) && !c.getDateCreated().isAfter(after),
                "dateCreated should be set close to now");
        assertTrue(Duration.between(before, c.getDateCreated()).toMillis() >= 0);
    }

    @Test
    void getLikes() {
        Comment c = new Comment("user", "message");
        assertEquals(0, c.getLikes());

        c.addLike();
        assertEquals(1, c.getLikes());

        c.addLike();
        assertEquals(2, c.getLikes());
    }

    @Test
    void setUser() {
        Comment c = new Comment("user", "message");
        assertEquals("user", c.getUser());

        c.setUser("newUser");
        assertEquals("newUser", c.getUser());
    }

    @Test
    void setMessage() {
        Comment c = new Comment("user", "message");
        assertEquals("message", c.getMessage());

        c.setMessage("new message");
        assertEquals("new message", c.getMessage());
    }
}
