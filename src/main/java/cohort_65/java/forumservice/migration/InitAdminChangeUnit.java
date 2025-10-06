package cohort_65.java.forumservice.migration;

import cohort_65.java.forumservice.accounting.dao.UserAccountRepository;
import cohort_65.java.forumservice.accounting.model.UserAccount;
import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;
import org.springframework.security.crypto.password.PasswordEncoder;

@ChangeUnit(id = "init-admin-userv1", order = "001", author = "system")
public class InitAdminChangeUnit {

    private final UserAccountRepository repo;
    private final PasswordEncoder encoder;

    public InitAdminChangeUnit(UserAccountRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Execution
    public void execute() {

        final String login = System.getenv().getOrDefault("ADMIN_LOGIN", "Sadmin");
        final String raw   = System.getenv().getOrDefault("ADMIN_PASSWORD", "Admin#12345");

        repo.findById(login).ifPresentOrElse(user -> {

            user.addRole("USER");
            user.addRole("ADMIN");
            repo.save(user);
        }, () -> {

            UserAccount u = new UserAccount(login, encoder.encode(raw), "System", "Administrator");
            u.addRole("USER");
            u.addRole("ADMIN");
            repo.save(u);
        });
    }

    @RollbackExecution
    public void rollback() {

        final String login = System.getenv().getOrDefault("ADMIN_LOGIN", "Sadmin");
        repo.deleteById(login);
    }
}

