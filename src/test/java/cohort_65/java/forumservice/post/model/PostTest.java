package cohort_65.java.forumservice.post.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PostTest {



    private Post newPost() {
        return new Post("title", "content", "author", new HashSet<>(Set.of("tag1")));
    }

    @Test
    void addLike() {
        Post post = newPost();
        assertEquals(0, post.getLikes());
        post.addLike();
        assertEquals(1, post.getLikes());
    }

    @Test
    void addTag() {
        Post post = newPost();

        boolean first = post.addTag("tag2");
        boolean duplicate = post.addTag("tag2");

        assertTrue(first);
        assertFalse(duplicate);
        assertTrue(post.getTags().contains("tag2"));
    }

    @Test
    void removeTag() {
        Post post = newPost();

        assertTrue(post.removeTag("tag1"));
        assertFalse(post.removeTag("tag1")); // already removed
        assertFalse(post.getTags().contains("tag1"));
    }

    @Test
    void addComment() {
        Post post = newPost();
        Comment c = new Comment("user", "message");

        assertTrue(post.addComment(c));
        assertTrue(post.getComments().contains(c));
        assertEquals(1, post.getComments().size());
    }

    @Test
    void removeComment() {
        Post post = newPost();
        Comment c = new Comment("user", "message");
        post.addComment(c);

        assertTrue(post.removeComment(c));
        assertFalse(post.getComments().contains(c));
        assertEquals(0, post.getComments().size());
    }

    @Test
    void setId() {
        Post post = newPost();
        post.setId("abc123");
        assertEquals("abc123", post.getId());
    }

    @Test
    void setTitle() {
        Post post = newPost();
        post.setTitle("new title");
        assertEquals("new title", post.getTitle());
    }

    @Test
    void setContent() {
        Post post = newPost();
        post.setContent("new content");
        assertEquals("new content", post.getContent());
    }

    @Test
    void setAuthor() {
        Post post = newPost();
        post.setAuthor("new author");
        assertEquals("new author", post.getAuthor());
    }

    @Test
    void setDateCreated() {
        Post post = newPost();
        LocalDateTime ts = LocalDateTime.now().minusDays(1);
        post.setDateCreated(ts);
        assertEquals(ts, post.getDateCreated());
    }
}
