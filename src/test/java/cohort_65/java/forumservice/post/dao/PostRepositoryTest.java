package cohort_65.java.forumservice.post.dao;

import cohort_65.java.forumservice.post.model.Post;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.StreamSupport;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
@ActiveProfiles("test")
@TestPropertySource(properties = {
        // Используем реальную Mongo:
        // 1) Если задана переменная окружения MONGODB_URI — берём её.
        // 2) Иначе подключаемся к локальной Mongo по умолчанию.
        "spring.data.mongodb.uri=${MONGODB_URI:mongodb://localhost:27017/forum_test}"
})
class PostRepositoryTest {

    @Autowired
    PostRepository repo;

    @BeforeEach
    void setUp() {
        repo.deleteAll();
    }

    @AfterEach
    void tearDown() {
        repo.deleteAll();
    }

    private Post post(String title, String content, String author, Set<String> tags, LocalDateTime created) {
        Post p = new Post(title, content, author, tags);
        p.setDateCreated(created);
        return p;
    }

    private static <T> List<T> toList(Iterable<T> it) {
        return StreamSupport.stream(it.spliterator(), false).toList();
    }

    @Test
    void findAllByAuthorIgnoreCase() {
        var p1 = post("A", "c", "Alice", new HashSet<>(Set.of("java", "spring")),
                LocalDateTime.of(2025, 3, 1, 9, 0));
        var p2 = post("B", "c", "ALICE", new HashSet<>(Set.of("kotlin")),
                LocalDateTime.of(2025, 3, 10, 9, 0));
        var p3 = post("C", "c", "Bob", new HashSet<>(Set.of("devops")),
                LocalDateTime.of(2025, 4, 1, 9, 0));
        repo.saveAll(List.of(p1, p2, p3));

        var found = toList(repo.findAllByAuthorIgnoreCase("alice"));

        assertEquals(2, found.size());
        assertTrue(found.stream().allMatch(p -> p.getAuthor().equalsIgnoreCase("alice")));
    }

    @Test
    void findAllByTagsIgnoreCaseIn() {
        var p1 = post("A", "c", "Alice", new HashSet<>(Set.of("java", "spring")),
                LocalDateTime.of(2025, 3, 1, 9, 0));
        var p2 = post("B", "c", "ALICE", new HashSet<>(Set.of("kotlin")),
                LocalDateTime.of(2025, 3, 10, 9, 0));
        var p3 = post("C", "c", "Bob", new HashSet<>(Set.of("devops")),
                LocalDateTime.of(2025, 4, 1, 9, 0));
        repo.saveAll(List.of(p1, p2, p3));

        var found = toList(repo.findAllByTagsIgnoreCaseIn(Set.of("SPRING", "kotlin")));

        assertEquals(2, found.size());
        assertTrue(found.stream().anyMatch(p -> p.getTitle().equals("A")));
        assertTrue(found.stream().anyMatch(p -> p.getTitle().equals("B")));
    }

    @Test
    void findAllByDateCreatedBetween() {
        var p1 = post("A", "c", "Alice", new HashSet<>(Set.of("java", "spring")),
                LocalDateTime.of(2025, 3, 1, 9, 0));
        var p2 = post("B", "c", "ALICE", new HashSet<>(Set.of("kotlin")),
                LocalDateTime.of(2025, 3, 10, 9, 0));
        var p3 = post("C", "c", "Bob", new HashSet<>(Set.of("devops")),
                LocalDateTime.of(2025, 4, 1, 9, 0));
        repo.saveAll(List.of(p1, p2, p3));

        var start = LocalDate.of(2025, 3, 1);
        var end = LocalDate.of(2025, 3, 31);

        var found = toList(repo.findAllByDateCreatedBetween(start, end));

        assertEquals(2, found.size());
        assertTrue(found.stream().allMatch(p -> {
            var d = p.getDateCreated().toLocalDate();
            return !d.isBefore(start) && !d.isAfter(end);
        }));
    }
}
