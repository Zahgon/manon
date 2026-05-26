package manon.service.user.impl;

import lombok.RequiredArgsConstructor;
import manon.document.user.UserSnapshotEntity;
import manon.repository.user.UserSnapshotRepository;
import manon.service.user.UserSnapshotService;
import manon.util.ExistForTesting;
import manon.util.Tools;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import static manon.util.Tools.endOfDay;
import static manon.util.Tools.startOfDay;

@Service
@RequiredArgsConstructor
@Transactional
public class UserSnapshotServiceImpl implements UserSnapshotService {

    private final UserSnapshotRepository userSnapshotRepository;

    @Override
    public long countToday() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteToday() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void keepRecent(Duration maxAge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public long count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public Optional<UserSnapshotEntity> findOne(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "AbstractIntegrationTest")
    public List<UserSnapshotEntity> findAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UserSnapshotEntity persist(UserSnapshotEntity entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public void persistAll(Iterable<UserSnapshotEntity> entities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting
    public void updateAll(Iterable<UserSnapshotEntity> entities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @ExistForTesting(why = "AbstractIntegrationTest")
    public void deleteAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
