package manon.service.user.impl;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import manon.document.user.QUserEntity;
import manon.document.user.UserEntity;
import manon.document.user.UserIdProjection;
import manon.dto.user.UserWithSnapshotsDto;
import manon.err.user.PasswordNotMatchException;
import manon.err.user.UserExistsException;
import manon.err.user.UserNotFoundException;
import manon.mapper.user.UserMapper;
import manon.model.user.RegistrationState;
import manon.model.user.form.UserUpdateForm;
import manon.repository.user.UserRepository;
import manon.service.user.PasswordEncoderService;
import manon.service.user.UserService;
import manon.util.ExistForTesting;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoderService passwordEncoderService;

    @Override
    public UserEntity readOne(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserWithSnapshotsDto readOneAndFetchUserSnapshotDtos(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(long userId, UserUpdateForm userUpdateForm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<UserEntity> findAll(Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<UserEntity> findByUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity readByUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserEntity create(UserEntity user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void encodeAndSetPassword(long id, String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRegistrationState(long id, RegistrationState registrationState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void validatePassword(String rawPassword, String encodedPassword) throws PasswordNotMatchException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<UserEntity> search(Predicate predicate, Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Page<UserEntity> searchByIdentity(String username, String nickname, String email, Pageable pageable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public UserEntity readOneAndFetchUserSnapshots(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public long count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public UserEntity persist(UserEntity user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public void existOrFail(long... ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public UserIdProjection readIdByUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "AbstractIntegrationTest")
    public void deleteAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
