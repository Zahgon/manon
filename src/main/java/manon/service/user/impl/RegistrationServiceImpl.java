package manon.service.user.impl;

import lombok.RequiredArgsConstructor;
import manon.app.Cfg;
import manon.document.user.UserEntity;
import manon.model.user.UserRole;
import manon.service.user.RegistrationService;
import manon.service.user.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static manon.model.user.RegistrationState.ACTIVE;
import static manon.model.user.RegistrationState.BANNED;
import static manon.model.user.RegistrationState.DELETED;
import static manon.model.user.RegistrationState.SUSPENDED;
import static manon.model.user.UserRole.ACTUATOR;
import static manon.model.user.UserRole.PLAYER;

@Service
@RequiredArgsConstructor
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

    private final Cfg cfg;

    private final UserService userService;

    @Override
    public UserEntity activate(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity ban(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity suspend(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity delete(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity registerPlayer(String username, String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity ensureActuator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity ensureAdmin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UserEntity ensureUser(String username, String password, UserRole... roles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
