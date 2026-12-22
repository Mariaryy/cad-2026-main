import com.example.demo.entity.LoginHistory;
import com.example.demo.repository.LoginHistoryRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.context.ApplicationListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class LoginListener implements ApplicationListener<AuthenticationSuccessEvent> {

    private final LoginHistoryRepository loginHistoryRepository;
    private final UserRepository userRepository;

    public LoginListener(LoginHistoryRepository loginHistoryRepository,
                         UserRepository userRepository) {
        this.loginHistoryRepository = loginHistoryRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void onApplicationEvent(AuthenticationSuccessEvent event) {
        String username = event.getAuthentication().getName();

        LoginHistory history = new LoginHistory();
        history.setLoginTime(LocalDateTime.now());
        history.setIpAddress("127.0.0.1");

        userRepository.findByEmail(username).ifPresent(history::setUser);
        loginHistoryRepository.save(history);
    }
}