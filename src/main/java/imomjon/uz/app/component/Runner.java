package imomjon.uz.app.component;

import imomjon.uz.app.modules.entity.Roles;
import imomjon.uz.app.modules.entity.User;
import imomjon.uz.app.modules.repo.RolesRepository;
import imomjon.uz.app.modules.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {
    private final RolesRepository rolesRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (rolesRepository.findAll().isEmpty()) {
            List<Roles> roles = rolesRepository.saveAll(new ArrayList<>(List.of(
                    new Roles("ROLE_MANAGER"),// Boshliq
                    new Roles("ROLE_SUPERVISOR"),// Ishboshqaruvchi
                    new Roles("ROLE_CHEF"),// Oshpaz
                    new Roles("ROLE_ASSISTANT") // Afissant / yordamchi
            )));

            if (userRepository.findAll().isEmpty()) {
                userRepository.save(new User("Imomjon", "Risqiboyev", "998945690569", "imomjonuzb@gmail.com", passwordEncoder.encode("root123"), roles));
            }
        }
    }
}
